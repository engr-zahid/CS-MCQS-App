package com.mcqsapp.quiz.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mcqsapp.quiz.AppContainer
import com.mcqsapp.quiz.data.content.SubjectCatalog
import com.mcqsapp.quiz.ui.badges.BadgesScreen
import com.mcqsapp.quiz.ui.badges.BadgesViewModel
import com.mcqsapp.quiz.ui.bookmarks.BookmarkQuestionsScreen
import com.mcqsapp.quiz.ui.bookmarks.BookmarkQuestionsViewModel
import com.mcqsapp.quiz.ui.bookmarks.BookmarkTopicsScreen
import com.mcqsapp.quiz.ui.bookmarks.BookmarkTopicsViewModel
import com.mcqsapp.quiz.ui.bookmarks.BookmarksScreen
import com.mcqsapp.quiz.ui.bookmarks.BookmarksViewModel
import com.mcqsapp.quiz.ui.mistakes.MistakeQuestionsScreen
import com.mcqsapp.quiz.ui.mistakes.MistakeQuestionsViewModel
import com.mcqsapp.quiz.ui.mistakes.MistakesScreen
import com.mcqsapp.quiz.ui.mistakes.MistakesViewModel
import com.mcqsapp.quiz.ui.quiz.QuizScreen
import com.mcqsapp.quiz.ui.quiz.QuizViewModel
import com.mcqsapp.quiz.ui.quiz.TopicScope
import com.mcqsapp.quiz.ui.subjects.SubjectListScreen
import com.mcqsapp.quiz.ui.subjects.SubjectListViewModel
import com.mcqsapp.quiz.ui.topics.TopicListScreen
import com.mcqsapp.quiz.ui.topics.TopicListViewModel
import kotlinx.coroutines.launch

@Composable
fun MCQSApp(container: AppContainer) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    NavHost(navController = navController, startDestination = Routes.SUBJECTS) {
        composable(Routes.SUBJECTS) {
            val viewModel: SubjectListViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        SubjectListViewModel(context, container.progressRepository, container.aggregateRepository)
                    }
                },
            )
            SubjectListScreen(
                viewModel = viewModel,
                onSubjectClick = { subject ->
                    coroutineScope.launch {
                        val hasTopics = container.questionRepository.hasTopics(subject.slug)
                        if (hasTopics) {
                            navController.navigate(Routes.topics(subject.slug))
                        } else {
                            navController.navigate(Routes.quiz(subject.slug))
                        }
                    }
                },
                onResumeClick = { slug, startId, endId ->
                    navController.navigate(Routes.quiz(slug, startId, endId))
                },
                onBookmarksClick = { navController.navigate(Routes.BOOKMARKS) },
                onMistakesClick = { navController.navigate(Routes.MISTAKES) },
                onBadgesClick = { navController.navigate(Routes.BADGES) },
            )
        }

        composable(Routes.MISTAKES) {
            val viewModel: MistakesViewModel = viewModel(
                factory = viewModelFactory {
                    initializer { MistakesViewModel(context, container.progressRepository) }
                },
            )
            MistakesScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onSubjectClick = { subject -> navController.navigate(Routes.mistakeQuestions(subject.slug)) },
            )
        }

        composable(
            route = Routes.MISTAKE_QUESTIONS,
            arguments = listOf(navArgument("slug") { type = NavType.StringType }),
        ) { backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug").orEmpty()
            val viewModel: MistakeQuestionsViewModel = viewModel(
                factory = viewModelFactory {
                    initializer { MistakeQuestionsViewModel(context, slug, container.questionRepository, container.progressRepository) }
                },
            )
            MistakeQuestionsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onRetry = { navController.navigate(Routes.mistakeQuiz(slug)) },
            )
        }

        composable(
            route = Routes.MISTAKE_QUIZ,
            arguments = listOf(navArgument("slug") { type = NavType.StringType }),
        ) { backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug").orEmpty()
            val subject = remember(slug) { SubjectCatalog.loadAll(context).first { it.slug == slug } }
            val viewModel: QuizViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        QuizViewModel(
                            slug = slug,
                            scope = null,
                            wrongOnly = true,
                            questionRepository = container.questionRepository,
                            progressRepository = container.progressRepository,
                            aggregateRepository = container.aggregateRepository,
                            soundPlayer = container.soundPlayer,
                        )
                    }
                },
            )
            QuizScreen(
                viewModel = viewModel,
                subjectName = subject.displayName,
                onClose = { navController.popBackStack() },
            )
        }

        composable(Routes.BADGES) {
            val viewModel: BadgesViewModel = viewModel(
                factory = viewModelFactory {
                    initializer { BadgesViewModel(container.progressRepository, container.aggregateRepository) }
                },
            )
            BadgesScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.BOOKMARKS) {
            val viewModel: BookmarksViewModel = viewModel(
                factory = viewModelFactory {
                    initializer { BookmarksViewModel(context, container.progressRepository) }
                },
            )
            BookmarksScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onSubjectClick = { subject ->
                    coroutineScope.launch {
                        val hasTopics = container.questionRepository.hasTopics(subject.slug)
                        if (hasTopics) {
                            navController.navigate(Routes.bookmarkTopics(subject.slug))
                        } else {
                            navController.navigate(Routes.bookmarkQuestions(subject.slug))
                        }
                    }
                },
            )
        }

        composable(
            route = Routes.BOOKMARK_TOPICS,
            arguments = listOf(navArgument("slug") { type = NavType.StringType }),
        ) { backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug").orEmpty()
            val viewModel: BookmarkTopicsViewModel = viewModel(
                factory = viewModelFactory {
                    initializer { BookmarkTopicsViewModel(context, slug, container.questionRepository, container.progressRepository) }
                },
            )
            BookmarkTopicsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onTopicClick = { topic ->
                    navController.navigate(Routes.bookmarkQuestions(slug, topic.scopeStartId, topic.scopeEndId))
                },
            )
        }

        composable(
            route = Routes.BOOKMARK_QUESTIONS,
            arguments = listOf(
                navArgument("slug") { type = NavType.StringType },
                navArgument("start") { type = NavType.IntType },
                navArgument("end") { type = NavType.IntType },
            ),
        ) { backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug").orEmpty()
            val start = backStackEntry.arguments?.getInt("start") ?: Routes.NO_SCOPE
            val end = backStackEntry.arguments?.getInt("end") ?: Routes.NO_SCOPE
            val viewModel: BookmarkQuestionsViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        BookmarkQuestionsViewModel(context, slug, start, end, container.questionRepository, container.progressRepository)
                    }
                },
            )
            BookmarkQuestionsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onQuestionClick = {
                    // "Uncategorized" bookmarks have no real topic range to scope a quiz to - fall back to the whole subject.
                    val quizStart = if (start == Routes.UNCATEGORIZED_SCOPE) Routes.NO_SCOPE else start
                    val quizEnd = if (end == Routes.UNCATEGORIZED_SCOPE) Routes.NO_SCOPE else end
                    navController.navigate(Routes.bookmarkQuiz(slug, quizStart, quizEnd))
                },
            )
        }

        composable(
            route = Routes.BOOKMARK_QUIZ,
            arguments = listOf(
                navArgument("slug") { type = NavType.StringType },
                navArgument("start") { type = NavType.IntType },
                navArgument("end") { type = NavType.IntType },
            ),
        ) { backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug").orEmpty()
            val start = backStackEntry.arguments?.getInt("start") ?: Routes.NO_SCOPE
            val end = backStackEntry.arguments?.getInt("end") ?: Routes.NO_SCOPE
            val scope = if (start == Routes.NO_SCOPE) null else TopicScope(start, end)
            val subject = remember(slug) { SubjectCatalog.loadAll(context).first { it.slug == slug } }
            val viewModel: QuizViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        QuizViewModel(
                            slug = slug,
                            scope = scope,
                            bookmarkedOnly = true,
                            questionRepository = container.questionRepository,
                            progressRepository = container.progressRepository,
                            aggregateRepository = container.aggregateRepository,
                            soundPlayer = container.soundPlayer,
                        )
                    }
                },
            )
            QuizScreen(
                viewModel = viewModel,
                subjectName = subject.displayName,
                onClose = { navController.popBackStack() },
            )
        }

        composable(
            route = Routes.TOPICS,
            arguments = listOf(navArgument("slug") { type = NavType.StringType }),
        ) { backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug").orEmpty()
            val subject = remember(slug) { SubjectCatalog.loadAll(context).first { it.slug == slug } }
            val viewModel: TopicListViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        TopicListViewModel(
                            context,
                            slug,
                            subject.displayName,
                            subject.emoji,
                            subject.colorHex,
                            container.questionRepository,
                            container.progressRepository,
                        )
                    }
                },
            )
            TopicListScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onTopicClick = { topic -> navController.navigate(Routes.quiz(slug, topic.startId, topic.endId)) },
            )
        }

        composable(
            route = Routes.QUIZ,
            arguments = listOf(
                navArgument("slug") { type = NavType.StringType },
                navArgument("start") { type = NavType.IntType },
                navArgument("end") { type = NavType.IntType },
            ),
        ) { backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug").orEmpty()
            val start = backStackEntry.arguments?.getInt("start") ?: Routes.NO_SCOPE
            val end = backStackEntry.arguments?.getInt("end") ?: Routes.NO_SCOPE
            val scope = if (start == Routes.NO_SCOPE) null else TopicScope(start, end)
            val subject = remember(slug) { SubjectCatalog.loadAll(context).first { it.slug == slug } }
            val viewModel: QuizViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        QuizViewModel(
                            slug = slug,
                            scope = scope,
                            questionRepository = container.questionRepository,
                            progressRepository = container.progressRepository,
                            aggregateRepository = container.aggregateRepository,
                            soundPlayer = container.soundPlayer,
                        )
                    }
                },
            )
            QuizScreen(
                viewModel = viewModel,
                subjectName = subject.displayName,
                onClose = { navController.popBackStack() },
            )
        }
    }
}
