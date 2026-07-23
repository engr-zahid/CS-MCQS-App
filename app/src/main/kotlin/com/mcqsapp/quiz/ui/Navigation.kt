package com.mcqsapp.quiz.ui

object Routes {
    const val SUBJECTS = "subjects"
    const val TOPICS = "topics/{slug}"
    const val QUIZ = "quiz/{slug}/{start}/{end}"

    /** -1/-1 for start/end means "whole subject, no topic scope". */
    const val NO_SCOPE = -1

    fun topics(slug: String) = "topics/$slug"
    fun quiz(slug: String, startId: Int = NO_SCOPE, endId: Int = NO_SCOPE) = "quiz/$slug/$startId/$endId"
}
