package com.mcqsapp.quiz.data.progress

import androidx.room.Entity

/** Per-question mastery record. Once a question is answered correctly it's mastered for good. */
@Entity(tableName = "question_progress", primaryKeys = ["subjectSlug", "questionId"])
data class QuestionProgressEntity(
    val subjectSlug: String,
    val questionId: Int,
    val isMastered: Boolean,
    val attempts: Int,
    val correctAttempts: Int,
    val lastAttemptAtEpochMs: Long,
)

data class SubjectMasteredCount(
    val subjectSlug: String,
    val masteredCount: Int,
)

/** Whole-table aggregates computed in SQL so the progress table never has to be loaded into memory. */
data class GlobalStatsRow(
    val questionsToday: Int,
    val totalMastered: Int,
    val totalAttempts: Int,
    val totalCorrect: Int,
)
