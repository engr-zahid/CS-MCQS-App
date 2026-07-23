package com.mcqsapp.quiz.ui.bookmarks

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcqsapp.quiz.data.content.Question
import com.mcqsapp.quiz.data.content.QuestionRepository
import com.mcqsapp.quiz.data.content.Subject
import com.mcqsapp.quiz.data.content.SubjectCatalog
import com.mcqsapp.quiz.data.progress.BookmarkEntity
import com.mcqsapp.quiz.data.progress.ProgressRepository
import com.mcqsapp.quiz.ui.Routes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Third level of the bookmarks flow: the actual bookmarked questions within one subject +
 * topic scope (or the "uncategorized" bucket, or the whole subject when it has no topics).
 */
class BookmarkQuestionsViewModel(
    context: Context,
    private val slug: String,
    private val scopeStartId: Int,
    private val scopeEndId: Int,
    private val questionRepository: QuestionRepository,
    private val progressRepository: ProgressRepository,
) : ViewModel() {
    val subject: Subject = SubjectCatalog.loadAll(context).first { it.slug == slug }

    private val _topicName = MutableStateFlow(subject.displayName)
    val topicName: StateFlow<String> = _topicName

    val questions: StateFlow<List<Question>> = progressRepository.observeBookmarksForSubject(slug)
        .map { bookmarks -> resolveQuestions(bookmarks) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        viewModelScope.launch { _topicName.value = resolveTopicName() }
    }

    private suspend fun resolveTopicName(): String = withContext(Dispatchers.IO) {
        when (scopeStartId) {
            Routes.NO_SCOPE -> subject.displayName
            Routes.UNCATEGORIZED_SCOPE -> "Other questions"
            else -> questionRepository.getTopics(slug)
                .find { it.startId == scopeStartId && it.endId == scopeEndId }
                ?.name
                ?: subject.displayName
        }
    }

    private suspend fun resolveQuestions(bookmarks: List<BookmarkEntity>): List<Question> =
        withContext(Dispatchers.IO) {
            val ids = bookmarks.map { it.questionId }
            val filteredIds = when (scopeStartId) {
                Routes.NO_SCOPE -> ids
                Routes.UNCATEGORIZED_SCOPE -> {
                    val topics = if (questionRepository.hasTopics(slug)) questionRepository.getTopics(slug) else emptyList()
                    ids.filter { id -> topics.none { id in it.startId..it.endId } }
                }
                else -> ids.filter { it in scopeStartId..scopeEndId }
            }
            if (filteredIds.isEmpty()) emptyList() else questionRepository.getQuestionsByIds(slug, filteredIds).sortedBy { it.id }
        }

    fun removeBookmark(questionId: Int) {
        viewModelScope.launch { progressRepository.setBookmarked(slug, questionId, false) }
    }
}
