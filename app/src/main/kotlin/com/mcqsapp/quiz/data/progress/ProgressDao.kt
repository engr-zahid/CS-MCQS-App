package com.mcqsapp.quiz.data.progress

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestionProgressDao {
    @Query("SELECT * FROM question_progress WHERE subjectSlug = :slug")
    suspend fun getForSubject(slug: String): List<QuestionProgressEntity>

    @Query("SELECT * FROM question_progress WHERE subjectSlug = :slug AND questionId = :questionId")
    suspend fun getOne(slug: String, questionId: Int): QuestionProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: QuestionProgressEntity)

    @Query("SELECT subjectSlug, COUNT(*) as masteredCount FROM question_progress WHERE isMastered = 1 GROUP BY subjectSlug")
    fun observeMasteredCounts(): Flow<List<SubjectMasteredCount>>

    /** Drives the Mistake Vault's subject list - one row per subject with at least one unmastered, attempted question. */
    @Query("SELECT subjectSlug, COUNT(*) as count FROM question_progress WHERE isMastered = 0 AND attempts > 0 GROUP BY subjectSlug")
    fun observeWrongCountsBySubject(): Flow<List<SubjectWrongCount>>

    @Query("SELECT * FROM question_progress WHERE subjectSlug = :slug AND isMastered = 0 AND attempts > 0 ORDER BY questionId")
    fun observeWrongForSubject(slug: String): Flow<List<QuestionProgressEntity>>

    @Query("SELECT questionId FROM question_progress WHERE subjectSlug = :slug AND isMastered = 0 AND attempts > 0")
    suspend fun getWrongQuestionIds(slug: String): List<Int>

    @Query("SELECT questionId FROM question_progress WHERE subjectSlug = :slug AND isMastered = 1")
    fun observeMasteredIds(slug: String): Flow<List<Int>>

    @Query("SELECT questionId FROM question_progress WHERE subjectSlug = :slug AND isMastered = 1")
    suspend fun getMasteredIds(slug: String): List<Int>

    @Query("DELETE FROM question_progress WHERE subjectSlug = :slug")
    suspend fun resetSubject(slug: String)

    @Query("DELETE FROM question_progress WHERE subjectSlug = :slug AND questionId BETWEEN :startId AND :endId")
    suspend fun resetRange(slug: String, startId: Int, endId: Int)

    @Query("DELETE FROM question_progress")
    suspend fun resetAll()

    @Query("SELECT * FROM question_progress ORDER BY lastAttemptAtEpochMs DESC LIMIT 1")
    fun observeLastAttempt(): Flow<QuestionProgressEntity?>

    @Query(
        "SELECT " +
            "COUNT(CASE WHEN lastAttemptAtEpochMs >= :startOfDayMs AND lastAttemptAtEpochMs < :endOfDayMs THEN 1 END) AS questionsToday, " +
            "COUNT(CASE WHEN isMastered = 1 THEN 1 END) AS totalMastered, " +
            "COALESCE(SUM(attempts), 0) AS totalAttempts, " +
            "COALESCE(SUM(correctAttempts), 0) AS totalCorrect " +
            "FROM question_progress",
    )
    fun observeGlobalStatsRow(startOfDayMs: Long, endOfDayMs: Long): Flow<GlobalStatsRow>
}

@Dao
interface UserStatsDao {
    @Query("SELECT * FROM user_stats WHERE id = 0")
    fun observe(): Flow<UserStatsEntity?>

    @Query("SELECT * FROM user_stats WHERE id = 0")
    suspend fun get(): UserStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: UserStatsEntity)

    @Query("DELETE FROM user_stats")
    suspend fun resetAll()
}
