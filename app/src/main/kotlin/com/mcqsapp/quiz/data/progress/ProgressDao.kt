package com.mcqsapp.quiz.data.progress

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestionProgressDao {
    @Query("SELECT * FROM question_progress WHERE subjectSlug = :slug")
    fun observeForSubject(slug: String): Flow<List<QuestionProgressEntity>>

    @Query("SELECT * FROM question_progress WHERE subjectSlug = :slug")
    suspend fun getForSubject(slug: String): List<QuestionProgressEntity>

    @Query("SELECT * FROM question_progress WHERE subjectSlug = :slug AND questionId = :questionId")
    suspend fun getOne(slug: String, questionId: Int): QuestionProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: QuestionProgressEntity)

    @Query("SELECT subjectSlug, COUNT(*) as masteredCount FROM question_progress WHERE isMastered = 1 GROUP BY subjectSlug")
    fun observeMasteredCounts(): Flow<List<SubjectMasteredCount>>

    @Query("DELETE FROM question_progress WHERE subjectSlug = :slug")
    suspend fun resetSubject(slug: String)

    @Query("DELETE FROM question_progress WHERE subjectSlug = :slug AND questionId BETWEEN :startId AND :endId")
    suspend fun resetRange(slug: String, startId: Int, endId: Int)

    @Query("DELETE FROM question_progress")
    suspend fun resetAll()

    @Query("SELECT * FROM question_progress ORDER BY lastAttemptAtEpochMs DESC LIMIT 1")
    fun observeLastAttempt(): Flow<QuestionProgressEntity?>

    @Query("SELECT * FROM question_progress")
    fun observeAll(): Flow<List<QuestionProgressEntity>>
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
