package com.mcqsapp.quiz.ui.subjects

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcqsapp.quiz.data.content.Subject
import com.mcqsapp.quiz.data.content.SubjectCatalog
import com.mcqsapp.quiz.data.progress.ProgressRepository
import com.mcqsapp.quiz.data.progress.UserStatsEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SubjectListViewModel(
    context: Context,
    private val progressRepository: ProgressRepository,
) : ViewModel() {
    val subjects: List<Subject> = SubjectCatalog.loadAll(context)

    val userStats: StateFlow<UserStatsEntity> = progressRepository.observeUserStats()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UserStatsEntity())

    val masteredCounts: StateFlow<Map<String, Int>> = progressRepository.observeMasteredCounts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())

    fun resetAllProgress() {
        viewModelScope.launch {
            progressRepository.resetAllProgress()
        }
    }
}
