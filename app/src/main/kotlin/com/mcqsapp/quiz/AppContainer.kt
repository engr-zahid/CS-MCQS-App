package com.mcqsapp.quiz

import android.content.Context
import com.mcqsapp.quiz.data.content.QuestionRepository
import com.mcqsapp.quiz.data.content.SubjectCatalog
import com.mcqsapp.quiz.data.progress.AggregateRepository
import com.mcqsapp.quiz.data.progress.ProgressRepository
import com.mcqsapp.quiz.sound.SoundPlayer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val questionRepository = QuestionRepository(appContext)
    val progressRepository = ProgressRepository(appContext)
    val aggregateRepository = AggregateRepository(appContext, questionRepository)
    val soundPlayer = SoundPlayer(appContext)

    init {
        // Starts alongside the splash screen so the one-time backfill (only runs once per
        // install, gated by row count) has a head start before the home screen appears.
        applicationScope.launch {
            aggregateRepository.ensurePopulated(SubjectCatalog.loadAll(appContext))
        }
    }
}
