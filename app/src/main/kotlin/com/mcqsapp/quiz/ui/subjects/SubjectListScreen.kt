package com.mcqsapp.quiz.ui.subjects

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mcqsapp.quiz.R
import com.mcqsapp.quiz.data.content.Subject
import com.mcqsapp.quiz.ui.components.StreakChip
import com.mcqsapp.quiz.ui.components.XpChip
import com.mcqsapp.quiz.ui.theme.DuoGreen
import kotlinx.coroutines.launch

private const val SHARE_TEXT = "I'm practicing Computer Science MCQs with the \"Computer Science MCQS\" " +
    "app — thousands of questions across 27 subjects, organized by topic. Give it a try!"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectListScreen(
    viewModel: SubjectListViewModel,
    onSubjectClick: (Subject) -> Unit,
    onBookmarksClick: () -> Unit,
) {
    val stats by viewModel.userStats.collectAsStateWithLifecycle()
    val masteredCounts by viewModel.masteredCounts.collectAsStateWithLifecycle()
    val totalMastered = masteredCounts.values.sum()
    val totalQuestions = viewModel.subjects.sumOf { it.questionCount }

    val context = LocalContext.current
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    var showCredits by remember { mutableStateOf(false) }
    var showResetConfirm by remember { mutableStateOf(false) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            AppDrawerContent(
                onShareApp = {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, SHARE_TEXT)
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Share app via"))
                    coroutineScope.launch { drawerState.close() }
                },
                onBookmarks = {
                    coroutineScope.launch { drawerState.close() }
                    onBookmarksClick()
                },
                onCredits = {
                    showCredits = true
                    coroutineScope.launch { drawerState.close() }
                },
                onResetProgress = {
                    showResetConfirm = true
                    coroutineScope.launch { drawerState.close() }
                },
            )
        },
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Computer Science MCQS", style = MaterialTheme.typography.headlineMedium) },
                    navigationIcon = {
                        IconButton(onClick = { coroutineScope.launch { drawerState.open() } }) {
                            Icon(Icons.Filled.Menu, contentDescription = "Menu")
                        }
                    },
                    actions = {
                        StreakChip(stats.currentStreak)
                        Row(modifier = Modifier.padding(start = 8.dp, end = 8.dp)) {
                            XpChip(stats.totalXp)
                        }
                    },
                )
            },
        ) { padding ->
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
            ) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    OverallProgressCard(mastered = totalMastered, total = totalQuestions)
                }
                items(viewModel.subjects, key = { it.slug }) { subject ->
                    SubjectCard(
                        subject = subject,
                        masteredCount = masteredCounts[subject.slug] ?: 0,
                        onClick = { onSubjectClick(subject) },
                    )
                }
            }
        }
    }

    if (showCredits) {
        CreditsDialog(onDismiss = { showCredits = false })
    }
    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text("Reset all progress?") },
            text = { Text("This clears your mastery, XP, and streak across every subject. This can't be undone.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.resetAllProgress()
                    showResetConfirm = false
                }) {
                    Text("Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) { Text("Cancel") }
            },
        )
    }
}

@Composable
private fun AppDrawerContent(
    onShareApp: () -> Unit,
    onBookmarks: () -> Unit,
    onCredits: () -> Unit,
    onResetProgress: () -> Unit,
) {
    ModalDrawerSheet {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.ic_launcher),
                    contentDescription = null,
                    modifier = Modifier
                        .size(44.dp)
                        .background(DuoGreen, RoundedCornerShape(12.dp)),
                )
                Spacer(Modifier.width(12.dp))
                Text("Computer Science MCQS", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
        }
        HorizontalDivider()
        Spacer(Modifier.height(8.dp))
        NavigationDrawerItem(
            label = { Text("Share App") },
            icon = { Icon(Icons.Filled.Share, contentDescription = null) },
            selected = false,
            onClick = onShareApp,
            modifier = Modifier.padding(horizontal = 12.dp),
        )
        NavigationDrawerItem(
            label = { Text("Bookmarks") },
            icon = { Icon(Icons.Filled.Bookmark, contentDescription = null) },
            selected = false,
            onClick = onBookmarks,
            modifier = Modifier.padding(horizontal = 12.dp),
        )
        NavigationDrawerItem(
            label = { Text("Credits") },
            icon = { Icon(Icons.Filled.Info, contentDescription = null) },
            selected = false,
            onClick = onCredits,
            modifier = Modifier.padding(horizontal = 12.dp),
        )
        NavigationDrawerItem(
            label = { Text("Reset All Progress") },
            icon = { Icon(Icons.Filled.RestartAlt, contentDescription = null) },
            selected = false,
            onClick = onResetProgress,
            modifier = Modifier.padding(horizontal = 12.dp),
        )
    }
}

@Composable
private fun CreditsDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Credits") },
        text = {
            Column {
                Text("Designed & Developed by", style = MaterialTheme.typography.bodyMedium)
                Text("Zahid Ali", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("Lecturer, Computer Science", style = MaterialTheme.typography.bodySmall)
                Text("GC Daggar, Buner", style = MaterialTheme.typography.bodySmall)
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        },
    )
}

@Composable
private fun OverallProgressCard(mastered: Int, total: Int) {
    val progress = if (total > 0) mastered / total.toFloat() else 0f

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = DuoGreen.copy(alpha = 0.14f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = "Overall Progress",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = "${(progress * 100).toInt()}%",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = DuoGreen,
                )
            }
            LinearProgressIndicator(
                progress = { progress },
                color = DuoGreen,
                trackColor = DuoGreen.copy(alpha = 0.15f),
                strokeCap = androidx.compose.ui.graphics.StrokeCap.Round,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .padding(top = 8.dp),
            )
            Text(
                text = "$mastered of $total questions mastered across all subjects",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                modifier = Modifier.padding(top = 6.dp),
            )
        }
    }
}

@Composable
private fun SubjectCard(subject: Subject, masteredCount: Int, onClick: () -> Unit) {
    val tint = runCatching { Color(android.graphics.Color.parseColor(subject.colorHex)) }
        .getOrDefault(MaterialTheme.colorScheme.primary)
    val progress = if (subject.questionCount > 0) masteredCount / subject.questionCount.toFloat() else 0f

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = tint.copy(alpha = 0.12f)),
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier
                    .background(tint.copy(alpha = 0.9f), RoundedCornerShape(12.dp))
                    .padding(10.dp),
            ) {
                Text(text = subject.emoji, fontSize = 22.sp)
            }
            Column {
                Text(
                    text = subject.displayName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                )
                Text(
                    text = "$masteredCount / ${subject.questionCount} mastered",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                )
                LinearProgressIndicator(
                    progress = { progress },
                    color = tint,
                    trackColor = tint.copy(alpha = 0.15f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .padding(top = 4.dp),
                )
            }
        }
    }
}
