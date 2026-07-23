package com.mcqsapp.quiz.ui.subjects

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcqsapp.quiz.data.content.Subject
import com.mcqsapp.quiz.data.content.SubjectCatalog
import com.mcqsapp.quiz.data.content.SubjectTopicStats
import com.mcqsapp.quiz.data.progress.AggregateRepository
import com.mcqsapp.quiz.data.progress.GlobalStats
import com.mcqsapp.quiz.data.progress.ProgressRepository
import com.mcqsapp.quiz.data.progress.UserStatsEntity
import com.mcqsapp.quiz.ui.Routes
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Where "Continue" on the resume card should take you; topicName null = subject has no topics table. */
data class ResumeInfo(
    val subjectSlug: String,
    val subjectName: String,
    val topicName: String?,
    val startId: Int,
    val endId: Int,
)

/**
 * Everything here is sourced from Room only - the `question_progress` table and the
 * `subject_aggregates` precomputed store - so opening this screen never touches any of the
 * 27 per-subject content databases. Aggregates are kept fresh by [AggregateRepository]
 * whenever a subject's progress changes; the one-time backfill runs from AppContainer.
 */
class SubjectListViewModel(
    context: Context,
    private val progressRepository: ProgressRepository,
    private val aggregateRepository: AggregateRepository,
) : ViewModel() {
    val subjects: List<Subject> = SubjectCatalog.loadAll(context)

    val userStats: StateFlow<UserStatsEntity> = progressRepository.observeUserStats()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UserStatsEntity())

    val masteredCounts: StateFlow<Map<String, Int>> = progressRepository.observeMasteredCounts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())

    val globalStats: StateFlow<GlobalStats> = progressRepository.observeGlobalStats()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GlobalStats(0, 0, 0))

    /** Missing entry = subject has no topics table, or its aggregate hasn't been computed yet. */
    val topicStats: StateFlow<Map<String, SubjectTopicStats>> = aggregateRepository.observeAll()
        .map { rows ->
            rows.filter { it.totalTopics > 0 }
                .associate { it.subjectSlug to SubjectTopicStats(it.totalTopics, it.completedTopics, it.topicWeightedFraction) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())

    /** True while the one-time aggregate backfill is still running (only ever visible on a fresh install). */
    val isBootstrapping: StateFlow<Boolean> = aggregateRepository.observeAll()
        .map { it.size < subjects.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), true)

    /** Live - reflects whichever question was most recently answered, anywhere in the app. */
    val resumeInfo: StateFlow<ResumeInfo?> = combine(
        progressRepository.observeLastAttempt(),
        aggregateRepository.observeAll(),
    ) { lastAttempt, aggregates ->
        val entity = lastAttempt ?: return@combine null
        val subject = subjects.find { it.slug == entity.subjectSlug } ?: return@combine null
        val aggregate = aggregates.find { it.subjectSlug == entity.subjectSlug }
        if (aggregate?.lastTopicName != null) {
            ResumeInfo(subject.slug, subject.displayName, aggregate.lastTopicName, aggregate.lastTopicStartId, aggregate.lastTopicEndId)
        } else {
            ResumeInfo(subject.slug, subject.displayName, null, Routes.NO_SCOPE, Routes.NO_SCOPE)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun resetAllProgress() {
        viewModelScope.launch {
            progressRepository.resetAllProgress()
            aggregateRepository.refreshAll(subjects)
        }
    }
}
