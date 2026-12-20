package com.footballquiz.audio

import android.media.AudioManager
import android.media.ToneGenerator

class SoundEffects {
    private val generator: ToneGenerator? = runCatching {
        ToneGenerator(AudioManager.STREAM_MUSIC, 65)
    }.getOrNull()

    fun playCorrect(enabled: Boolean) {
        if (!enabled) return
        runCatching { generator?.startTone(ToneGenerator.TONE_PROP_ACK, 160) }
    }

    fun playWrong(enabled: Boolean) {
        if (!enabled) return
        runCatching { generator?.startTone(ToneGenerator.TONE_SUP_ERROR, 220) }
    }

    fun playVictory(enabled: Boolean) {
        if (!enabled) return
        runCatching { generator?.startTone(ToneGenerator.TONE_PROP_BEEP2, 300) }
    }

    fun release() {
        runCatching { generator?.release() }
    }
}
