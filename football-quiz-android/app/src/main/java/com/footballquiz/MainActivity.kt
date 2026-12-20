package com.footballquiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.footballquiz.audio.SoundEffects
import com.footballquiz.data.LocalProgressStore
import com.footballquiz.ui.FootballQuizApp
import com.footballquiz.ui.QuizViewModel
import com.footballquiz.ui.theme.FootballQuizTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val progressStore = LocalProgressStore(applicationContext)
        val soundEffects = SoundEffects()

        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return QuizViewModel(progressStore, soundEffects) as T
            }
        }
        val viewModel = ViewModelProvider(this, factory)[QuizViewModel::class.java]

        setContent {
            FootballQuizTheme {
                FootballQuizApp(viewModel = viewModel)
            }
        }
    }
}
