package com.mcqsapp.quiz.data.progress

import android.content.Context
import com.mcqsapp.quiz.data.content.QuestionRepository
import com.mcqsapp.quiz.data.content.Subject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

/**
 * Owns the `subject_aggregates` table: the only thing the home screen reads from. Every
 * value in it is derived from a subject's content database, but that database is only ever
 * opened here - once per subject at backfill time, and again for just that one subject
 * whenever its progress changes. The home screen itself never touches a subject database.
 */
class AggregateRepository(
    context: Context,
    private val questionRepository: QuestionRepository,
) {
    private val db = ProgressDatabase.get(context)
    private val aggregateDao = db.subjectAggregateDao()
    private val progressDao = db.questionProgressDao()

    fun observeAll(): Flow<List<SubjectAggregateEntity>> = aggregateDao.observeAll()

    /** One-time backfill. No-ops once every current subject already has a row. */
    suspend fun ensurePopulated(subjects: List<Subject>) {
        if (aggregateDao.count() >= subjects.size) return
        coroutineScope {
            subjects.map { subject -> async { refreshSubject(subject.slug) } }.awaitAll()
        }
    }

    suspend fun refreshAll(subjects: List<Subject>) = coroutineScope {
        subjects.map { subject -> async { refreshSubject(subject.slug) } }.awaitAll()
    }

    /** Recomputes and upserts the aggregate row for one subject. The only per-answer DB touch. */
    suspend fun refreshSubject(slug: String) = withContext(Dispatchers.IO) {
        val progress = progressDao.getForSubject(slug)
        val masteredIds = progress.filter { it.isMastered }.map { it.questionId }
        val stats = questionRepository.computeSubjectTopicStats(slug, masteredIds)

        var lastTopicName: String? = null
        var lastTopicStartId = -1
        var lastTopicEndId = -1
        val lastAttempt = progress.maxByOrNull { it.lastAttemptAtEpochMs }
        if (lastAttempt != null && questionRepository.hasTopics(slug)) {
            val topic = questionRepository.getTopics(slug)
                .find { lastAttempt.questionId in it.startId..it.endId }
            if (topic != null) {
                lastTopicName = topic.name
                lastTopicStartId = topic.startId
                lastTopicEndId = topic.endId
            }
        }

        aggregateDao.upsert(
            SubjectAggregateEntity(
                subjectSlug = slug,
                totalTopics = stats?.totalTopics ?: 0,
                completedTopics = stats?.completedTopics ?: 0,
                topicWeightedFraction = stats?.topicWeightedFraction ?: 0f,
                lastTopicName = lastTopicName,
                lastTopicStartId = lastTopicStartId,
                lastTopicEndId = lastTopicEndId,
                updatedAtEpochMs = System.currentTimeMillis(),
            ),
        )
    }
}
