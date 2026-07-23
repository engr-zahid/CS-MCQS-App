package com.mcqsapp.quiz.data.content

/**
 * Topic-weighted progress snapshot for one subject, used on the home screen row.
 * Null (not returned) for subjects with no `topics` table (e.g. microprocessors) -
 * those fall back to plain question-level progress in the UI.
 */
data class SubjectTopicStats(
    val totalTopics: Int,
    val completedTopics: Int,
    /** Sum over all topics of min(masteredInTopic / topicQuestionCount, 1), divided by totalTopics. */
    val topicWeightedFraction: Float,
)
