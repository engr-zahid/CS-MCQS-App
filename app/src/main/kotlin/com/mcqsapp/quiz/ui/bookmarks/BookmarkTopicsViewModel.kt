package com.mcqsapp.quiz.ui.bookmarks

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcqsapp.quiz.data.content.QuestionRepository
import com.mcqsapp.quiz.data.content.Subject
import com.mcqsapp.quiz.data.content.SubjectCatalog
import com.mcqsapp.quiz.data.progress.BookmarkEntity
import com.mcqsapp.quiz.data.progress.ProgressRepository
import com.mcqsapp.quiz.ui.Routes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.withContext

/** One row on the topic-picker screen: a topic (or the "uncategorized" bucket) with at least one bookmark. */
data class BookmarkedTopicSummary(
    val topicName: String,
    val scopeStartId: Int,
    val scopeEndId: Int,
    val count: Int,
)

/**
 * Second level of the bookmarks flow: which topics within one subject have bookmarks. Opens
 * that subject's content database once, to read its topic ranges - never any other subject's.
 */
class BookmarkTopicsViewModel(
    context: Context,
    private val slug: String,
    private val questionRepository: QuestionRepository,
    private val progressRepository: ProgressRepository,
) : ViewModel() {
    val subject: Subject = SubjectCatalog.loadAll(context).first { it.slug == slug }

    val topicSummaries: StateFlow<List<BookmarkedTopicSummary>> = progressRepository.observeBookmarksForSubject(slug)
        .map { bookmarks -> buildTopicSummaries(bookmarks) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private suspend fun buildTopicSummaries(bookmarks: List<BookmarkEntity>): List<BookmarkedTopicSummary> =
        withContext(Dispatchers.IO) {
            val ids = bookmarks.map { it.questionId }
            if (ids.isEmpty()) return@withContext emptyList()

            val topics = if (questionRepository.hasTopics(slug)) questionRepository.getTopics(slug) else emptyList()
            if (topics.isEmpty()) {
                return@withContext listOf(BookmarkedTopicSummary("All questions", Routes.NO_SCOPE, Routes.NO_SCOPE, ids.size))
            }

            val covered = mutableSetOf<Int>()
            val summaries = topics.mapNotNull { topic ->
                val inRange = ids.filter { it in topic.startId..topic.endId }
                if (inRange.isEmpty()) return@mapNotNull null
                covered += inRange
                BookmarkedTopicSummary(topic.name, topic.startId, topic.endId, inRange.size)
            }
            val uncategorizedCount = ids.count { it !in covered }
            if (uncategorizedCount > 0) {
                summaries + BookmarkedTopicSummary("Other questions", Routes.UNCATEGORIZED_SCOPE, Routes.UNCATEGORIZED_SCOPE, uncategorizedCount)
            } else {
                summaries
            }
        }
}
