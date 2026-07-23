package com.mcqsapp.quiz.ui.subjects

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcqsapp.quiz.data.content.QuestionRepository
import com.mcqsapp.quiz.data.content.Subject
import com.mcqsapp.quiz.data.content.SubjectCatalog
import com.mcqsapp.quiz.data.content.SubjectTopicStats
import com.mcqsapp.quiz.data.progress.GlobalStats
import com.mcqsapp.quiz.data.progress.ProgressRepository
import com.mcqsapp.quiz.data.progress.QuestionProgressEntity
import com.mcqsapp.quiz.data.progress.UserStatsEntity
import com.mcqsapp.quiz.ui.Routes
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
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

class SubjectListViewModel(
    context: Context,
    private val questionRepository: QuestionRepository,
    private val progressRepository: ProgressRepository,
) : ViewModel() {
    val subjects: List<Subject> = SubjectCatalog.loadAll(context)

    val userStats: StateFlow<UserStatsEntity> = progressRepository.observeUserStats()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UserStatsEntity())

    val masteredCounts: StateFlow<Map<String, Int>> = progressRepository.observeMasteredCounts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())

    val globalStats: StateFlow<GlobalStats> = progressRepository.observeGlobalStats()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GlobalStats(0, 0, 0))

    /** Live - reflects whatever question was most recently answered, anywhere in the app. */
    val resumeInfo: StateFlow<ResumeInfo?> = progressRepository.observeLastAttempt()
        .map { entity -> entity?.let { resolveResumeInfo(it) } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    /**
     * Per-subject topic completion, computed once (opens every subject's DB) and cached for
     * the rest of the app session - deliberately not reactive, to avoid re-scanning 26
     * databases on every mastery change. Missing entry = subject has no topics table.
     */
    private val _topicStats = MutableStateFlow<Map<String, SubjectTopicStats>>(emptyMap())
    val topicStats: StateFlow<Map<String, SubjectTopicStats>> = _topicStats

    init {
        viewModelScope.launch {
            val results = subjects.map { subject ->
                async {
                    val mastered = progressRepository.getSubjectProgress(subject.slug)
                        .filter { it.isMastered }
                        .map { it.questionId }
                        .toSet()
                    subject.slug to questionRepository.computeSubjectTopicStats(subject.slug, mastered)
                }
            }.awaitAll()
            _topicStats.value = results.mapNotNull { (slug, stats) -> stats?.let { slug to it } }.toMap()
        }
    }

    private suspend fun resolveResumeInfo(entity: QuestionProgressEntity): ResumeInfo? {
        val subject = subjects.find { it.slug == entity.subjectSlug } ?: return null
        if (!questionRepository.hasTopics(entity.subjectSlug)) {
            return ResumeInfo(subject.slug, subject.displayName, null, Routes.NO_SCOPE, Routes.NO_SCOPE)
        }
        val topic = questionRepository.getTopics(entity.subjectSlug)
            .find { entity.questionId in it.startId..it.endId }
        return if (topic != null) {
            ResumeInfo(subject.slug, subject.displayName, topic.name, topic.startId, topic.endId)
        } else {
            ResumeInfo(subject.slug, subject.displayName, null, Routes.NO_SCOPE, Routes.NO_SCOPE)
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            progressRepository.resetAllProgress()
        }
    }
}
