package com.mcqsapp.quiz.ui.bookmarks

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcqsapp.quiz.data.content.Subject
import com.mcqsapp.quiz.data.content.SubjectCatalog
import com.mcqsapp.quiz.data.progress.ProgressRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class BookmarkedSubjectSummary(val subject: Subject, val count: Int)

/** Top level of the bookmarks flow: which subjects have bookmarks, and how many. Room-only - no content database is opened here. */
class BookmarksViewModel(
    context: Context,
    private val progressRepository: ProgressRepository,
) : ViewModel() {
    private val subjects: List<Subject> = SubjectCatalog.loadAll(context)

    val subjectSummaries: StateFlow<List<BookmarkedSubjectSummary>> = progressRepository.observeBookmarkCountsBySubject()
        .map { counts -> subjects.mapNotNull { subject -> counts[subject.slug]?.let { BookmarkedSubjectSummary(subject, it) } } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
