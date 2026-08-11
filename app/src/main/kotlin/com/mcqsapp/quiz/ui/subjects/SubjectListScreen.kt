package com.mcqsapp.quiz.ui.subjects

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mcqsapp.quiz.R
import com.mcqsapp.quiz.data.content.Subject
import com.mcqsapp.quiz.data.content.SubjectTopicStats
import com.mcqsapp.quiz.data.progress.GlobalStats
import com.mcqsapp.quiz.ui.theme.DuoGold
import com.mcqsapp.quiz.ui.theme.DuoGreen
import com.mcqsapp.quiz.ui.theme.DuoRed
import com.mcqsapp.quiz.ui.theme.MCQSNightTheme
import java.text.NumberFormat
import kotlinx.coroutines.launch

private const val SHARE_TEXT = "I'm practicing Computer Science MCQs with the \"Computer Science MCQS\" " +
    "app — thousands of questions across 27 subjects, organized by topic. Give it a try!"

private val numberFormat = NumberFormat.getIntegerInstance()

@Composable
fun SubjectListScreen(
    viewModel: SubjectListViewModel,
    onSubjectClick: (Subject) -> Unit,
    onResumeClick: (slug: String, startId: Int, endId: Int) -> Unit,
    onBookmarksClick: () -> Unit,
    onMistakesClick: () -> Unit,
    onBadgesClick: () -> Unit,
) {
    val stats by viewModel.userStats.collectAsStateWithLifecycle()
    val masteredCounts by viewModel.masteredCounts.collectAsStateWithLifecycle()
    val topicStats by viewModel.topicStats.collectAsStateWithLifecycle()
    val globalStats by viewModel.globalStats.collectAsStateWithLifecycle()
    val resumeInfo by viewModel.resumeInfo.collectAsStateWithLifecycle()
    val isBootstrapping by viewModel.isBootstrapping.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    var showCredits by remember { mutableStateOf(false) }
    var showResetConfirm by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    val filteredSubjects = remember(viewModel.subjects, searchQuery) {
        if (searchQuery.isBlank()) {
            viewModel.subjects
        } else {
            viewModel.subjects.filter { it.displayName.contains(searchQuery, ignoreCase = true) }
        }
    }

    MCQSNightTheme {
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
                    onMistakes = {
                        coroutineScope.launch { drawerState.close() }
                        onMistakesClick()
                    },
                    onBadges = {
                        coroutineScope.launch { drawerState.close() }
                        onBadgesClick()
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
                containerColor = MaterialTheme.colorScheme.background,
                topBar = {
                    Column {
                        HomeTopBar(
                            streak = stats.currentStreak,
                            xp = stats.totalXp,
                            onMenuClick = { coroutineScope.launch { drawerState.open() } },
                        )
                        if (isBootstrapping) {
                            LinearProgressIndicator(modifier = Modifier.fillMaxWidth().height(2.dp))
                        }
                    }
                },
            ) { padding ->
                LazyColumn(
                    contentPadding = PaddingValues(vertical = 4.dp),
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize(),
                ) {
                    if (resumeInfo != null) {
                        item {
                            ResumeCard(
                                resumeInfo = resumeInfo!!,
                                onClick = { onResumeClick(resumeInfo!!.subjectSlug, resumeInfo!!.startId, resumeInfo!!.endId) },
                            )
                        }
                    }
                    item {
                        StatsStrip(globalStats = globalStats)
                    }
                    item {
                        SubjectSearchField(
                            query = searchQuery,
                            onQueryChange = { searchQuery = it },
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        )
                    }
                    if (searchQuery.isBlank()) {
                        item {
                            Text(
                                text = "SUBJECTS",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(start = 16.dp, top = 4.dp, bottom = 4.dp),
                            )
                        }
                    }
                    if (filteredSubjects.isEmpty()) {
                        item {
                            Text(
                                text = "No subjects match \"$searchQuery\"",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 24.dp),
                            )
                        }
                    }
                    items(filteredSubjects, key = { it.slug }) { subject ->
                        SubjectRow(
                            subject = subject,
                            masteredCount = masteredCounts[subject.slug] ?: 0,
                            topicStats = topicStats[subject.slug],
                            isResumeTarget = resumeInfo?.subjectSlug == subject.slug,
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
}

@Composable
private fun HomeTopBar(streak: Int, xp: Int, onMenuClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(56.dp)
            .padding(horizontal = 4.dp),
    ) {
        IconButton(onClick = onMenuClick) {
            Icon(Icons.Filled.Menu, contentDescription = "Menu", tint = MaterialTheme.colorScheme.onBackground)
        }
        Text(
            text = "Computer Science",
            style = MaterialTheme.typography.titleLarge,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f),
        )
        StatPill(icon = Icons.Filled.LocalFireDepartment, value = streak, tint = DuoRed)
        Spacer(Modifier.width(8.dp))
        StatPill(icon = Icons.Filled.Star, value = xp, tint = DuoGold)
        Spacer(Modifier.width(8.dp))
    }
}

@Composable
private fun StatPill(icon: androidx.compose.ui.graphics.vector.ImageVector, value: Int, tint: Color) {
    Surface(shape = RoundedCornerShape(20.dp), color = tint.copy(alpha = 0.16f)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(16.dp))
            Text(
                text = " $value",
                style = MaterialTheme.typography.labelLarge,
                color = tint,
            )
        }
    }
}

@Composable
private fun ResumeCard(resumeInfo: ResumeInfo, onClick: () -> Unit) {
    val subtitle = if (resumeInfo.topicName != null) {
        "${resumeInfo.subjectName} · ${resumeInfo.topicName}"
    } else {
        resumeInfo.subjectName
    }

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFF0C447C),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(64.dp),
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
        ) {
            Text(
                text = "Pick up where you left off",
                fontSize = 12.sp,
                color = Color(0xFFB5D4F4),
            )
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = subtitle,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFFE6F1FB),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = "Continue →",
                    fontSize = 13.sp,
                    color = Color(0xFFB5D4F4),
                )
            }
        }
    }
}

@Composable
private fun SubjectSearchField(query: String, onQueryChange: (String) -> Unit, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
        ) {
            Icon(
                Icons.Filled.Search,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp),
            )
            Spacer(Modifier.width(10.dp))
            Box(modifier = Modifier.weight(1f)) {
                if (query.isEmpty()) {
                    Text(
                        text = "Search subjects",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onBackground),
                    cursorBrush = androidx.compose.ui.graphics.SolidColor(MaterialTheme.colorScheme.onBackground),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }, modifier = Modifier.size(20.dp)) {
                    Icon(
                        Icons.Filled.Clear,
                        contentDescription = "Clear search",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun StatsStrip(globalStats: GlobalStats) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        StatCard(label = "Today", value = numberFormat.format(globalStats.questionsToday), modifier = Modifier.weight(1f))
        StatCard(label = "Mastered", value = numberFormat.format(globalStats.totalMastered), modifier = Modifier.weight(1f))
        StatCard(
            label = "Accuracy",
            value = "${globalStats.accuracyPercent}%",
            valueColor = if (globalStats.accuracyPercent >= 70) Color(0xFF5DCAA5) else null,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier, valueColor: Color? = null) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFF1C1C22),
        modifier = modifier,
    ) {
        Column(modifier = Modifier.padding(9.dp)) {
            Text(text = label, fontSize = 11.sp, color = Color(0xFF9A9AA3))
            Text(
                text = value,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                color = valueColor ?: MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
private fun SubjectRow(
    subject: Subject,
    masteredCount: Int,
    topicStats: SubjectTopicStats?,
    isResumeTarget: Boolean,
    onClick: () -> Unit,
) {
    val palette = remember(subject.slug, subject.colorHex) { subjectPalette(subject.slug, subject.colorHex) }
    val code = remember(subject.displayName) { subjectCode(subject.displayName) }

    val progress = topicStats?.topicWeightedFraction
        ?: if (subject.questionCount > 0) masteredCount / subject.questionCount.toFloat() else 0f

    val metaText = if (topicStats != null) {
        "${topicStats.totalTopics} units · ${numberFormat.format(subject.questionCount)} MCQs"
    } else {
        "${numberFormat.format(subject.questionCount)} MCQs"
    }

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(14.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(palette.tint, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = code,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = if (code.length > 3) 11.sp else 14.sp,
                    color = palette.accent,
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 14.dp, end = 10.dp),
            ) {
                Text(
                    text = subject.displayName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = metaText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 2.dp),
                )
                Spacer(Modifier.height(9.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    color = palette.accent,
                    trackColor = Color(0xFF2A2A30),
                    strokeCap = StrokeCap.Round,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                )
            }

            SubjectStateBadge(
                isResumeTarget = isResumeTarget,
                masteredCount = masteredCount,
                progress = progress,
                accent = palette.accent,
            )
        }
    }
}

@Composable
private fun SubjectStateBadge(isResumeTarget: Boolean, masteredCount: Int, progress: Float, accent: Color) {
    val (text, filled) = when {
        isResumeTarget -> "GO" to true
        masteredCount > 0 -> "${(progress * 100).toInt()}%" to false
        else -> "NEW" to false
    }
    val badgeColor = if (masteredCount > 0 || isResumeTarget) accent else MaterialTheme.colorScheme.onSurfaceVariant

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (filled) badgeColor else badgeColor.copy(alpha = 0.15f),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.ExtraBold,
            color = if (filled) MaterialTheme.colorScheme.background else badgeColor,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
        )
    }
}

@Composable
private fun AppDrawerContent(
    onShareApp: () -> Unit,
    onBookmarks: () -> Unit,
    onMistakes: () -> Unit,
    onBadges: () -> Unit,
    onCredits: () -> Unit,
    onResetProgress: () -> Unit,
) {
    ModalDrawerSheet {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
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
            label = { Text("Mistake Vault") },
            icon = { Icon(Icons.Filled.History, contentDescription = null) },
            selected = false,
            onClick = onMistakes,
            modifier = Modifier.padding(horizontal = 12.dp),
        )
        NavigationDrawerItem(
            label = { Text("Achievements") },
            icon = { Icon(Icons.Filled.EmojiEvents, contentDescription = null) },
            selected = false,
            onClick = onBadges,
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
