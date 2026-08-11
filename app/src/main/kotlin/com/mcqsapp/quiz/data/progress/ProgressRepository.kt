package com.mcqsapp.quiz.data.progress

import android.content.Context
import java.time.LocalDate
import java.time.ZoneId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

data class AnswerResult(
    val isCorrect: Boolean,
    val xpEarned: Int,
    val newStreak: Int,
)

data class GlobalStats(
    val questionsToday: Int,
    val totalMastered: Int,
    val accuracyPercent: Int,
)

class ProgressRepository(context: Context) {
    private val db = ProgressDatabase.get(context)
    private val questionDao = db.questionProgressDao()
    private val statsDao = db.userStatsDao()
    private val bookmarkDao = db.bookmarkDao()

    fun observeIsBookmarked(slug: String, questionId: Int): Flow<Boolean> =
        bookmarkDao.observeIsBookmarked(slug, questionId)

    /** subjectSlug -> number of bookmarks, for the top-level bookmarks screen. No content database touched. */
    fun observeBookmarkCountsBySubject(): Flow<Map<String, Int>> =
        bookmarkDao.observeCountsBySubject().map { rows -> rows.associate { it.subjectSlug to it.count } }

    fun observeBookmarksForSubject(slug: String): Flow<List<BookmarkEntity>> = bookmarkDao.observeForSubject(slug)

    suspend fun getBookmarkedIds(slug: String): Set<Int> = bookmarkDao.getQuestionIdsForSubject(slug).toSet()

    suspend fun setBookmarked(slug: String, questionId: Int, bookmarked: Boolean) {
        if (bookmarked) {
            bookmarkDao.insert(BookmarkEntity(slug, questionId, System.currentTimeMillis()))
        } else {
            bookmarkDao.delete(slug, questionId)
        }
    }

    suspend fun getSubjectProgress(slug: String): List<QuestionProgressEntity> =
        questionDao.getForSubject(slug)

    fun observeMasteredIds(slug: String): Flow<List<Int>> =
        questionDao.observeMasteredIds(slug)

    suspend fun getMasteredIds(slug: String): List<Int> =
        questionDao.getMasteredIds(slug)

    /** subjectSlug -> number of unmastered, attempted-at-least-once questions, for the Mistake Vault. */
    fun observeWrongCountsBySubject(): Flow<Map<String, Int>> =
        questionDao.observeWrongCountsBySubject().map { rows -> rows.associate { it.subjectSlug to it.count } }

    fun observeWrongForSubject(slug: String): Flow<List<QuestionProgressEntity>> = questionDao.observeWrongForSubject(slug)

    suspend fun getWrongIds(slug: String): Set<Int> = questionDao.getWrongQuestionIds(slug).toSet()

    /** subjectSlug -> number of mastered questions, for showing progress on the subject list. */
    fun observeMasteredCounts(): Flow<Map<String, Int>> =
        questionDao.observeMasteredCounts().map { rows -> rows.associate { it.subjectSlug to it.masteredCount } }

    /** Streak decays to 0 for display once a day has been missed, without mutating storage. */
    fun observeUserStats(): Flow<UserStatsEntity> =
        statsDao.observe().map { raw ->
            val stats = raw ?: UserStatsEntity()
            val today = LocalDate.now().toEpochDay()
            if (stats.lastActiveEpochDay in (today - 1)..today) {
                stats
            } else {
                stats.copy(currentStreak = 0)
            }
        }

    suspend fun resetSubject(slug: String) {
        questionDao.resetSubject(slug)
    }

    suspend fun resetRange(slug: String, startId: Int, endId: Int) {
        questionDao.resetRange(slug, startId, endId)
    }

    fun observeLastAttempt(): Flow<QuestionProgressEntity?> = questionDao.observeLastAttempt()

    /** Today/mastered/accuracy are all derived from existing per-question attempt fields - no new storage.
     *  Aggregated in SQL; the day boundary is captured per collection, so the flow restarting
     *  (e.g. returning to the screen) picks up a date rollover. */
    fun observeGlobalStats(): Flow<GlobalStats> = flow {
        val zone = ZoneId.systemDefault()
        val startOfDayMs = LocalDate.now().atStartOfDay(zone).toInstant().toEpochMilli()
        val endOfDayMs = LocalDate.now().plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli()
        emitAll(
            questionDao.observeGlobalStatsRow(startOfDayMs, endOfDayMs).map { row ->
                val accuracyPercent = if (row.totalAttempts > 0) row.totalCorrect * 100 / row.totalAttempts else 0
                GlobalStats(row.questionsToday, row.totalMastered, accuracyPercent)
            },
        )
    }

    suspend fun resetAllProgress() {
        questionDao.resetAll()
        statsDao.resetAll()
    }

    suspend fun recordAnswer(slug: String, questionId: Int, selectedIndex: Int, isCorrect: Boolean): AnswerResult {
        val existing = questionDao.getOne(slug, questionId)
        questionDao.upsert(
            QuestionProgressEntity(
                subjectSlug = slug,
                questionId = questionId,
                isMastered = isCorrect || (existing?.isMastered ?: false),
                attempts = (existing?.attempts ?: 0) + 1,
                correctAttempts = (existing?.correctAttempts ?: 0) + if (isCorrect) 1 else 0,
                lastAttemptAtEpochMs = System.currentTimeMillis(),
                lastWrongOptionIndex = if (isCorrect) existing?.lastWrongOptionIndex else selectedIndex,
            ),
        )

        val xpEarned = if (isCorrect) XP_PER_CORRECT else 0

        val stats = statsDao.get() ?: UserStatsEntity()
        val today = LocalDate.now().toEpochDay()
        val newStreak = when (stats.lastActiveEpochDay) {
            today -> stats.currentStreak.coerceAtLeast(1)
            today - 1 -> stats.currentStreak + 1
            else -> 1
        }
        statsDao.upsert(
            stats.copy(
                totalXp = stats.totalXp + xpEarned,
                currentStreak = newStreak,
                longestStreak = maxOf(stats.longestStreak, newStreak),
                lastActiveEpochDay = today,
            ),
        )

        return AnswerResult(isCorrect, xpEarned, newStreak)
    }

    companion object {
        const val XP_PER_CORRECT = 10
    }
}
