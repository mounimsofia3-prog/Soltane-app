package com.footballquiz.data

import android.content.Context
import com.footballquiz.model.AppLanguage

data class SavedProgress(
    val language: AppLanguage?,
    val playerName: String,
    val totalPoints: Int,
    val totalCorrect: Int,
    val totalAnswered: Int,
    val bestStreak: Int,
    val quizzesCompleted: Int,
    val soundEnabled: Boolean,
    val animationsEnabled: Boolean,
    val timerEnabled: Boolean
)

class LocalProgressStore(context: Context) {
    private val prefs = context.getSharedPreferences("football_quiz_prefs", Context.MODE_PRIVATE)

    fun load(): SavedProgress {
        val rawLang = prefs.getString("language", null)
        val lang = AppLanguage.entries.firstOrNull { it.code == rawLang }
        return SavedProgress(
            language = lang,
            playerName = prefs.getString("player_name", "Player") ?: "Player",
            totalPoints = prefs.getInt("total_points", 0),
            totalCorrect = prefs.getInt("total_correct", 0),
            totalAnswered = prefs.getInt("total_answered", 0),
            bestStreak = prefs.getInt("best_streak", 0),
            quizzesCompleted = prefs.getInt("quizzes_completed", 0),
            soundEnabled = prefs.getBoolean("sound_enabled", true),
            animationsEnabled = prefs.getBoolean("animations_enabled", true),
            timerEnabled = prefs.getBoolean("timer_enabled", true)
        )
    }

    fun save(progress: SavedProgress) {
        prefs.edit()
            .putString("language", progress.language?.code)
            .putString("player_name", progress.playerName)
            .putInt("total_points", progress.totalPoints)
            .putInt("total_correct", progress.totalCorrect)
            .putInt("total_answered", progress.totalAnswered)
            .putInt("best_streak", progress.bestStreak)
            .putInt("quizzes_completed", progress.quizzesCompleted)
            .putBoolean("sound_enabled", progress.soundEnabled)
            .putBoolean("animations_enabled", progress.animationsEnabled)
            .putBoolean("timer_enabled", progress.timerEnabled)
            .apply()
    }

    fun resetKeepLanguage(language: AppLanguage?) {
        val next = SavedProgress(
            language = language,
            playerName = "Player",
            totalPoints = 0,
            totalCorrect = 0,
            totalAnswered = 0,
            bestStreak = 0,
            quizzesCompleted = 0,
            soundEnabled = true,
            animationsEnabled = true,
            timerEnabled = true
        )
        save(next)
    }
}
