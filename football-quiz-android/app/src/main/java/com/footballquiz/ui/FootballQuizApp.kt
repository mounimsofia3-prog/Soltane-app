package com.footballquiz.ui

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.footballquiz.model.AppLanguage
import com.footballquiz.model.AppRoute
import com.footballquiz.model.Difficulty
import com.footballquiz.model.QuizMode
import com.footballquiz.ui.screens.HomeScreen
import com.footballquiz.ui.screens.LanguageScreen
import com.footballquiz.ui.screens.LeaderboardScreen
import com.footballquiz.ui.screens.QuizScreen
import com.footballquiz.ui.screens.SettingsScreen
import com.footballquiz.ui.theme.NeonGreen
import com.footballquiz.ui.theme.ObsidianBlack
import com.footballquiz.ui.theme.TextMuted

@Composable
fun FootballQuizApp(viewModel: QuizViewModel) {
    val state by viewModel.uiState.collectAsState()
    val isRtl = state.language == AppLanguage.AR
    val direction = if (isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        if (state.route == AppRoute.LANGUAGE) {
            LanguageScreen(
                selectedLanguage = state.language,
                initialName = state.playerName,
                onConfirm = { lang, name -> viewModel.confirmLanguage(lang, name) }
            )
            return@CompositionLocalProvider
        }

        val showBottomBar = state.route != AppRoute.QUIZ
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .background(ObsidianBlack),
            containerColor = ObsidianBlack,
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar(
                        containerColor = Color(0xFF07100C),
                        contentColor = Color.White
                    ) {
                        val navItems = listOf(
                            Triple(AppRoute.HOME, labelFor(state.language, "home"), Icons.Default.Home),
                            Triple(AppRoute.DAILY, labelFor(state.language, "daily"), Icons.Default.CalendarToday),
                            Triple(AppRoute.LEADERBOARD, labelFor(state.language, "rank"), Icons.Default.Leaderboard),
                            Triple(AppRoute.SETTINGS, labelFor(state.language, "settings"), Icons.Default.Settings)
                        )
                        navItems.forEach { (route, label, icon) ->
                            val selected = state.route == route
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    if (route == AppRoute.DAILY) {
                                        viewModel.startQuiz(QuizMode.DAILY, Difficulty.MEDIUM)
                                    } else {
                                        viewModel.navigateTo(route)
                                    }
                                },
                                icon = { Icon(imageVector = icon, contentDescription = label) },
                                label = { Text(label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color(0xFF04140B),
                                    selectedTextColor = NeonGreen,
                                    indicatorColor = NeonGreen,
                                    unselectedIconColor = TextMuted,
                                    unselectedTextColor = TextMuted
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                Crossfade(targetState = state.route, label = "screen-transition") { target ->
                    when (target) {
                        AppRoute.LANGUAGE -> LanguageScreen(
                            selectedLanguage = state.language,
                            initialName = state.playerName,
                            onConfirm = { lang, name -> viewModel.confirmLanguage(lang, name) }
                        )
                        AppRoute.HOME, AppRoute.DAILY -> HomeScreen(
                            state = state,
                            onDifficultyChange = { viewModel.setDifficulty(it) },
                            onStartTrivia = { viewModel.startQuiz(QuizMode.TRIVIA, state.selectedDifficulty) },
                            onStartMatch = { viewModel.startQuiz(QuizMode.MATCH, state.selectedDifficulty) },
                            onStartDaily = { viewModel.startQuiz(QuizMode.DAILY, Difficulty.MEDIUM) }
                        )
                        AppRoute.QUIZ -> QuizScreen(
                            state = state,
                            onSelectOption = { viewModel.selectOption(it) },
                            onNext = { viewModel.nextQuestion() },
                            onReplay = { viewModel.startQuiz(state.activeMode, state.selectedDifficulty) },
                            onExit = { viewModel.navigateTo(AppRoute.HOME) },
                            onLeaderboard = { viewModel.navigateTo(AppRoute.LEADERBOARD) }
                        )
                        AppRoute.LEADERBOARD -> LeaderboardScreen(state = state)
                        AppRoute.SETTINGS -> SettingsScreen(
                            state = state,
                            onLanguageChange = { viewModel.changeLanguage(it) },
                            onNameSave = { viewModel.updatePlayerName(it) },
                            onSoundToggle = { viewModel.toggleSound() },
                            onAnimationsToggle = { viewModel.toggleAnimations() },
                            onTimerToggle = { viewModel.toggleTimer() },
                            onResetProgress = { viewModel.resetLocalProgress() }
                        )
                    }
                }
            }
        }
    }
}

private fun labelFor(lang: AppLanguage, key: String): String = when (key) {
    "home" -> when (lang) {
        AppLanguage.AR -> "الرئيسية"
        AppLanguage.FR -> "Accueil"
        AppLanguage.EN -> "Home"
    }
    "daily" -> when (lang) {
        AppLanguage.AR -> "اليومي"
        AppLanguage.FR -> "Quotidien"
        AppLanguage.EN -> "Daily"
    }
    "rank" -> when (lang) {
        AppLanguage.AR -> "الترتيب"
        AppLanguage.FR -> "Classement"
        AppLanguage.EN -> "Rank"
    }
    else -> when (lang) {
        AppLanguage.AR -> "الإعدادات"
        AppLanguage.FR -> "Paramètres"
        AppLanguage.EN -> "Settings"
    }
}