package com.mcqsapp.quiz

import android.content.Context
import com.mcqsapp.quiz.data.content.QuestionRepository
import com.mcqsapp.quiz.data.progress.ProgressRepository
import com.mcqsapp.quiz.sound.SoundPlayer

class AppContainer(context: Context) {
    val questionRepository = QuestionRepository(context.applicationContext)
    val progressRepository = ProgressRepository(context.applicationContext)
    val soundPlayer = SoundPlayer(context.applicationContext)
}
