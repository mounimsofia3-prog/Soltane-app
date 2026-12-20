package com.footballquiz.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.footballquiz.audio.SoundEffects
import com.footballquiz.data.LocalProgressStore
import com.footballquiz.data.QuestionBank
import com.footballquiz.data.SavedProgress
import com.footballquiz.model.AppLanguage
import com.footballquiz.model.AppRoute
import com.footballquiz.model.Difficulty
import com.footballquiz.model.QuizMode
import com.footballquiz.model.QuizQuestion
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizUiState(
    val route: AppRoute = AppRoute.LANGUAGE,
    val language: AppLanguage = AppLanguage.EN,
    val playerName: String = "Player",
    val selectedDifficulty: Difficulty = Difficulty.MEDIUM,
    val activeMode: QuizMode = QuizMode.TRIVIA,
    val activeQuestions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOption: Int? = null,
    val timedOut: Boolean = false,
    val timeLeft: Int = 15,
    val roundScore: Int = 0,
    val roundCorrect: Int = 0,
    val currentStreak: Int = 0,
    val roundBestStreak: Int = 0,
    val isRoundFinished: Boolean = false,
    val totalPoints: Int = 0,
    val totalCorrect: Int = 0,
    val totalAnswered: Int = 0,
    val bestStreak: Int = 0,
    val quizzesCompleted: Int = 0,
    val soundEnabled: Boolean = true,
    val animationsEnabled: Boolean = true,
    val timerEnabled: Boolean = true
)

class QuizViewModel(
    private val store: LocalProgressStore,
    private val soundEffects: SoundEffects
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()
    private var timerJob: Job? = null

    init {
        val saved = store.load()
        _uiState.update {
            it.copy(
                route = if (saved.language == null) AppRoute.LANGUAGE else AppRoute.HOME,
                language = saved.language ?: AppLanguage.EN,
                playerName = saved.playerName,
                totalPoints = saved.totalPoints,
                totalCorrect = saved.totalCorrect,
                totalAnswered = saved.totalAnswered,
                bestStreak = saved.bestStreak,
                quizzesCompleted = saved.quizzesCompleted,
                soundEnabled = saved.soundEnabled,
                animationsEnabled = saved.animationsEnabled,
                timerEnabled = saved.timerEnabled
            )
        }
    }

    private fun persist(state: QuizUiState) {
        store.save(
            SavedProgress(
                language = state.language,
                playerName = state.playerName,
                totalPoints = state.totalPoints,
                totalCorrect = state.totalCorrect,
                totalAnswered = state.totalAnswered,
                bestStreak = state.bestStreak,
                quizzesCompleted = state.quizzesCompleted,
                soundEnabled = state.soundEnabled,
                animationsEnabled = state.animationsEnabled,
                timerEnabled = state.timerEnabled
            )
        )
    }

    fun confirmLanguage(language: AppLanguage, nickname: String) {
        _uiState.update {
            val updated = it.copy(
                language = language,
                playerName = nickname.ifBlank { "Player" },
                route = AppRoute.HOME
            )
            persist(updated)
            updated
        }
    }

    fun changeLanguage(language: AppLanguage) {
        _uiState.update {
            val updated = it.copy(language = language)
            persist(updated)
            updated
        }
    }

    fun updatePlayerName(name: String) {
        _uiState.update {
            val updated = it.copy(playerName = name.ifBlank { "Player" })
            persist(updated)
            updated
        }
    }

    fun setDifficulty(difficulty: Difficulty) {
        _uiState.update { it.copy(selectedDifficulty = difficulty) }
    }

    fun navigateTo(route: AppRoute) {
        timerJob?.cancel()
        _uiState.update { it.copy(route = route) }
    }

    fun startQuiz(mode: QuizMode, difficulty: Difficulty) {
        val round = QuestionBank.buildRound(mode, difficulty)
        _uiState.update {
            it.copy(
                route = AppRoute.QUIZ,
                activeMode = mode,
                selectedDifficulty = difficulty,
                activeQuestions = round,
                currentIndex = 0,
                selectedOption = null,
                timedOut = false,
                timeLeft = 15,
                roundScore = 0,
                roundCorrect = 0,
                currentStreak = 0,
                roundBestStreak = 0,
                isRoundFinished = false
            )
        }
        startTimerIfEnabled()
    }

    private fun startTimerIfEnabled() {
        timerJob?.cancel()
        if (!_uiState.value.timerEnabled) return
        timerJob = viewModelScope.launch {
            while (_uiState.value.timeLeft > 0 && _uiState.value.selectedOption == null && !_uiState.value.isRoundFinished) {
                delay(1000)
                val next = (_uiState.value.timeLeft - 1).coerceAtLeast(0)
                if (next == 0) {
                    soundEffects.playWrong(_uiState.value.soundEnabled)
                    _uiState.update { it.copy(timeLeft = 0, timedOut = true, currentStreak = 0) }
                } else {
                    _uiState.update { it.copy(timeLeft = next) }
                }
            }
        }
    }

    fun selectOption(optionIndex: Int) {
        val current = _uiState.value
        val question = current.activeQuestions.getOrNull(current.currentIndex) ?: return
        if (current.selectedOption != null || current.timedOut) return

        timerJob?.cancel()
        val isCorrect = optionIndex == question.correctIndex
        if (isCorrect) {
            soundEffects.playCorrect(current.soundEnabled)
            val multiplier = if (current.activeMode == QuizMode.DAILY) 1.25 else 1.0
            val speedBonus = if (current.timerEnabled) current.timeLeft * 4 else 0
            val streakBonus = current.currentStreak * 25
            val earned = (question.difficulty.basePoints * multiplier).toInt() + speedBonus + streakBonus
            val nextStreak = current.currentStreak + 1
            _uiState.update {
                it.copy(
                    selectedOption = optionIndex,
                    roundScore = it.roundScore + earned,
                    roundCorrect = it.roundCorrect + 1,
                    currentStreak = nextStreak,
                    roundBestStreak = maxOf(it.roundBestStreak, nextStreak)
                )
            }
        } else {
            soundEffects.playWrong(current.soundEnabled)
            _uiState.update { it.copy(selectedOption = optionIndex, currentStreak = 0) }
        }
    }

    fun nextQuestion() {
        val current = _uiState.value
        if (current.currentIndex + 1 >= current.activeQuestions.size) {
            soundEffects.playVictory(current.soundEnabled)
            _uiState.update {
                val finished = it.copy(
                    isRoundFinished = true,
                    totalPoints = it.totalPoints + it.roundScore,
                    totalCorrect = it.totalCorrect + it.roundCorrect,
                    totalAnswered = it.totalAnswered + it.activeQuestions.size,
                    bestStreak = maxOf(it.bestStreak, it.roundBestStreak),
                    quizzesCompleted = it.quizzesCompleted + 1
                )
                persist(finished)
                finished
            }
        } else {
            _uiState.update {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedOption = null,
                    timedOut = false,
                    timeLeft = 15
                )
            }
            startTimerIfEnabled()
        }
    }

    fun toggleSound() {
        _uiState.update {
            val updated = it.copy(soundEnabled = !it.soundEnabled)
            persist(updated)
            updated
        }
    }

    fun toggleAnimations() {
        _uiState.update {
            val updated = it.copy(animationsEnabled = !it.animationsEnabled)
            persist(updated)
            updated
        }
    }

    fun toggleTimer() {
        _uiState.update {
            val updated = it.copy(timerEnabled = !it.timerEnabled)
            persist(updated)
            updated
        }
    }

    fun resetLocalProgress() {
        store.resetKeepLanguage(_uiState.value.language)
        _uiState.update {
            it.copy(
                totalPoints = 0,
                totalCorrect = 0,
                totalAnswered = 0,
                bestStreak = 0,
                quizzesCompleted = 0,
                playerName = "Player"
            )
        }
    }

    override fun onCleared() {
        timerJob?.cancel()
        soundEffects.release()
        super.onCleared()
    }
}
