package com.mcqsapp.quiz.data.content

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class QuestionRepository(private val context: Context) {

    suspend fun getAllQuestions(slug: String): List<Question> =
        withContext(Dispatchers.IO) {
            readQuestions(slug, "SELECT id, question, option_a, option_b, option_c, option_d, correct_index, explanation FROM questions ORDER BY id", null)
        }

    suspend fun getQuestionsInRange(slug: String, startId: Int, endId: Int): List<Question> =
        withContext(Dispatchers.IO) {
            readQuestions(
                slug,
                "SELECT id, question, option_a, option_b, option_c, option_d, correct_index, explanation " +
                    "FROM questions WHERE id BETWEEN ? AND ? ORDER BY id",
                arrayOf(startId.toString(), endId.toString()),
            )
        }

    suspend fun getQuestionsByIds(slug: String, ids: List<Int>): List<Question> =
        withContext(Dispatchers.IO) {
            if (ids.isEmpty()) return@withContext emptyList()
            val placeholders = ids.joinToString(",") { "?" }
            readQuestions(
                slug,
                "SELECT id, question, option_a, option_b, option_c, option_d, correct_index, explanation " +
                    "FROM questions WHERE id IN ($placeholders) ORDER BY id",
                ids.map { it.toString() }.toTypedArray(),
            )
        }

    suspend fun hasTopics(slug: String): Boolean =
        withContext(Dispatchers.IO) {
            val db = ContentDatabaseProvider.getDatabase(context, slug)
            db.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='topics'", null).use {
                it.moveToFirst()
            }
        }

    suspend fun getTopics(slug: String): List<Topic> =
        withContext(Dispatchers.IO) {
            val db = ContentDatabaseProvider.getDatabase(context, slug)
            val cursor = db.rawQuery(
                "SELECT name, start_id, end_id, " +
                    "(SELECT COUNT(*) FROM questions q WHERE q.id BETWEEN t.start_id AND t.end_id) " +
                    "FROM topics t ORDER BY sort_order",
                null,
            )
            val result = mutableListOf<Topic>()
            cursor.use {
                while (it.moveToNext()) {
                    result += Topic(
                        name = it.getString(0),
                        startId = it.getInt(1),
                        endId = it.getInt(2),
                        questionCount = it.getInt(3),
                    )
                }
            }
            result
        }

    /** Null if the subject has no `topics` table. [masteredQuestionIds] is that subject's list of mastered ids. */
    suspend fun computeSubjectTopicStats(slug: String, masteredQuestionIds: List<Int>): SubjectTopicStats? =
        withContext(Dispatchers.IO) {
            if (!hasTopics(slug)) return@withContext null
            val topics = getTopics(slug)
            if (topics.isEmpty()) return@withContext null

            val sortedIds = toSortedIdArray(masteredQuestionIds)
            var completed = 0
            var weightedSum = 0f
            for (topic in topics) {
                if (topic.questionCount <= 0) continue
                val masteredInTopic = countIdsInRange(sortedIds, topic.startId, topic.endId)
                if (masteredInTopic >= topic.questionCount) completed++
                weightedSum += (masteredInTopic.toFloat() / topic.questionCount).coerceAtMost(1f)
            }
            SubjectTopicStats(
                totalTopics = topics.size,
                completedTopics = completed,
                topicWeightedFraction = weightedSum / topics.size,
            )
        }

    private fun readQuestions(slug: String, sql: String, args: Array<String>?): List<Question> {
        val db = ContentDatabaseProvider.getDatabase(context, slug)
        val cursor = db.rawQuery(sql, args)
        val result = mutableListOf<Question>()
        cursor.use {
            while (it.moveToNext()) {
                result += Question(
                    id = it.getInt(0),
                    text = it.getString(1),
                    options = listOf(it.getString(2), it.getString(3), it.getString(4), it.getString(5)),
                    correctIndex = it.getInt(6),
                    explanation = it.getString(7),
                )
            }
        }
        return result
    }
}
