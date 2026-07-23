package com.mcqsapp.quiz.data.progress

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Per-subject snapshot of everything the home screen shows, precomputed so the home screen
 * never has to open a subject's content database. Refreshed for one subject at a time as its
 * progress changes; backfilled for every subject once, on first launch or after a schema bump.
 */
@Entity(tableName = "subject_aggregates")
data class SubjectAggregateEntity(
    @PrimaryKey val subjectSlug: String,
    val totalTopics: Int,
    val completedTopics: Int,
    val topicWeightedFraction: Float,
    val lastTopicName: String?,
    val lastTopicStartId: Int,
    val lastTopicEndId: Int,
    val updatedAtEpochMs: Long,
)

@Dao
interface SubjectAggregateDao {
    @Query("SELECT * FROM subject_aggregates")
    fun observeAll(): Flow<List<SubjectAggregateEntity>>

    @Query("SELECT COUNT(*) FROM subject_aggregates")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: SubjectAggregateEntity)

    @Query("DELETE FROM subject_aggregates")
    suspend fun clearAll()
}
