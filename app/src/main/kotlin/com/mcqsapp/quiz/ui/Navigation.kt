package com.mcqsapp.quiz.ui

object Routes {
    const val SUBJECTS = "subjects"
    const val TOPICS = "topics/{slug}"
    const val QUIZ = "quiz/{slug}/{start}/{end}"
    const val BOOKMARKS = "bookmarks"
    const val BOOKMARK_TOPICS = "bookmarks/{slug}"
    const val BOOKMARK_QUESTIONS = "bookmarks/{slug}/{start}/{end}"
    const val BOOKMARK_QUIZ = "bookmarkQuiz/{slug}/{start}/{end}"
    const val MISTAKES = "mistakes"
    const val MISTAKE_QUESTIONS = "mistakes/{slug}"
    const val MISTAKE_QUIZ = "mistakeQuiz/{slug}"
    const val BADGES = "badges"

    /** -1/-1 for start/end means "whole subject, no topic scope". */
    const val NO_SCOPE = -1

    /** Bookmarks that belong to a subject with a topics table but fall outside every defined range. */
    const val UNCATEGORIZED_SCOPE = -2

    fun topics(slug: String) = "topics/$slug"
    fun quiz(slug: String, startId: Int = NO_SCOPE, endId: Int = NO_SCOPE) = "quiz/$slug/$startId/$endId"
    fun bookmarkTopics(slug: String) = "bookmarks/$slug"
    fun bookmarkQuestions(slug: String, startId: Int = NO_SCOPE, endId: Int = NO_SCOPE) = "bookmarks/$slug/$startId/$endId"
    fun bookmarkQuiz(slug: String, startId: Int = NO_SCOPE, endId: Int = NO_SCOPE) = "bookmarkQuiz/$slug/$startId/$endId"
    fun mistakeQuestions(slug: String) = "mistakes/$slug"
    fun mistakeQuiz(slug: String) = "mistakeQuiz/$slug"
}
