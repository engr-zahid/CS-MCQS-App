package com.mcqsapp.quiz.ui.badges

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mcqsapp.quiz.data.progress.AggregateRepository
import com.mcqsapp.quiz.data.progress.ProgressRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class Badge(
    val name: String,
    val description: String,
    val icon: ImageVector,
    val unlocked: Boolean,
)

/**
 * A small set of achievements computed entirely from data already tracked (mastery counts,
 * streak, bookmarks, per-subject topic completion) - no fake profile, no new storage.
 */
class BadgesViewModel(
    progressRepository: ProgressRepository,
    aggregateRepository: AggregateRepository,
) : ViewModel() {
    val badges: StateFlow<List<Badge>> = combine(
        progressRepository.observeUserStats(),
        progressRepository.observeMasteredCounts(),
        progressRepository.observeBookmarkCountsBySubject(),
        aggregateRepository.observeAll(),
    ) { stats, masteredCounts, bookmarkCounts, aggregates ->
        val totalMastered = masteredCounts.values.sum()
        val totalBookmarks = bookmarkCounts.values.sum()
        val anySubjectComplete = aggregates.any { it.totalTopics > 0 && it.completedTopics >= it.totalTopics }
        buildBadges(
            longestStreak = stats.longestStreak,
            totalMastered = totalMastered,
            totalBookmarks = totalBookmarks,
            anySubjectComplete = anySubjectComplete,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private fun buildBadges(
        longestStreak: Int,
        totalMastered: Int,
        totalBookmarks: Int,
        anySubjectComplete: Boolean,
    ): List<Badge> = listOf(
        Badge("First Steps", "Master your first question", Icons.Filled.Flag, totalMastered >= 1),
        Badge("Century", "Master 100 questions", Icons.Filled.Star, totalMastered >= 100),
        Badge("Grinder", "Master 500 questions", Icons.Filled.WorkspacePremium, totalMastered >= 500),
        Badge("7-Day Streak", "Practice 7 days in a row", Icons.Filled.LocalFireDepartment, longestStreak >= 7),
        Badge("30-Day Streak", "Practice 30 days in a row", Icons.Filled.Whatshot, longestStreak >= 30),
        Badge("100-Day Streak", "Practice 100 days in a row", Icons.Filled.EmojiEvents, longestStreak >= 100),
        Badge("Subject Cleared", "Complete every topic in one subject", Icons.Filled.Verified, anySubjectComplete),
        Badge("Bookworm", "Bookmark 10 questions to revisit", Icons.Filled.Bookmark, totalBookmarks >= 10),
    )
}
