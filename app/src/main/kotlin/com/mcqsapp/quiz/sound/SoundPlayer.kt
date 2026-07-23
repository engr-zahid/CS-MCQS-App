package com.mcqsapp.quiz.sound

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import com.mcqsapp.quiz.R

/** Thin wrapper around SoundPool for the app's short UI feedback effects. */
class SoundPlayer(context: Context) {
    private val appContext = context.applicationContext

    private val soundPool = SoundPool.Builder()
        .setMaxStreams(4)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build(),
        )
        .build()

    private val correctId = soundPool.load(appContext, R.raw.sfx_correct, 1)
    private val incorrectId = soundPool.load(appContext, R.raw.sfx_incorrect, 1)
    private val completeId = soundPool.load(appContext, R.raw.sfx_complete, 1)
    private val tapId = soundPool.load(appContext, R.raw.sfx_tap, 1)

    fun playCorrect() = play(correctId)
    fun playIncorrect() = play(incorrectId)
    fun playComplete() = play(completeId)
    fun playTap() = play(tapId)

    private fun play(soundId: Int) {
        soundPool.play(soundId, 1f, 1f, 1, 0, 1f)
    }

    fun release() {
        soundPool.release()
    }
}
