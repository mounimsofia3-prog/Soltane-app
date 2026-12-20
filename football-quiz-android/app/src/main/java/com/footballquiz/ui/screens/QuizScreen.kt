package com.footballquiz.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.footballquiz.model.AppLanguage
import com.footballquiz.ui.QuizUiState
import com.footballquiz.ui.theme.CardSurface
import com.footballquiz.ui.theme.NeonGreen
import com.footballquiz.ui.theme.ObsidianBlack
import com.footballquiz.ui.theme.TextMuted
import com.footballquiz.ui.theme.TextPrimary

@Composable
fun QuizScreen(
    state: QuizUiState,
    onSelectOption: (Int) -> Unit,
    onNext: () -> Unit,
    onReplay: () -> Unit,
    onExit: () -> Unit,
    onLeaderboard: () -> Unit
) {
    val lang = state.language

    if (state.isRoundFinished) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ObsidianBlack)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = when (lang) {
                    AppLanguage.AR -> "نهاية الجولة"
                    AppLanguage.FR -> "Fin du match"
                    AppLanguage.EN -> "Full Time"
                },
                color = NeonGreen,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CardSurface),
                border = BorderStroke(1.dp, Color(0x4422F575))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "${state.roundScore} pts",
                        color = NeonGreen,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "${state.roundCorrect} / ${state.activeQuestions.size}",
                        color = TextPrimary,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Best streak: ${state.roundBestStreak}",
                        color = TextMuted,
                        fontSize = 14.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onReplay,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NeonGreen,
                    contentColor = Color(0xFF04140B)
                )
            ) {
                Text(
                    when (lang) {
                        AppLanguage.AR -> "جولة جديدة"
                        AppLanguage.FR -> "Rejouer"
                        AppLanguage.EN -> "Play Again"
                    },
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(
                onClick = onLeaderboard,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    when (lang) {
                        AppLanguage.AR -> "الترتيب"
                        AppLanguage.FR -> "Classement"
                        AppLanguage.EN -> "Leaderboard"
                    },
                    color = TextPrimary
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = onExit,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    when (lang) {
                        AppLanguage.AR -> "الرئيسية"
                        AppLanguage.FR -> "Accueil"
                        AppLanguage.EN -> "Home"
                    },
                    color = TextMuted
                )
            }
        }
        return
    }

    val question = state.activeQuestions.getOrNull(state.currentIndex) ?: return
    val isAnswered = state.selectedOption != null || state.timedOut
    val isCorrect = state.selectedOption == question.correctIndex
    val progress = (state.currentIndex + if (isAnswered) 1 else 0).toFloat() / state.activeQuestions.size.coerceAtLeast(1)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${state.currentIndex + 1} / ${state.activeQuestions.size}",
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            if (state.timerEnabled) {
                Text(
                    text = "${state.timeLeft}s",
                    color = if (state.timeLeft <= 5 && !isAnswered) Color(0xFFFF6B7A) else NeonGreen,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp
                )
            }
            Text(
                text = "${state.roundScore} pts",
                color = NeonGreen,
                fontWeight = FontWeight.Bold
            )
        }

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(6.dp),
            color = NeonGreen,
            trackColor = Color(0xFF10241A)
        )

        question.matchMeta?.let { meta ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF06130D)),
                border = BorderStroke(1.dp, Color(0x3322F575))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(meta.competition.get(lang), color = TextMuted, fontSize = 12.sp)
                        Text(meta.date, color = TextMuted, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(meta.homeTeam.get(lang), color = TextPrimary, fontWeight = FontWeight.Bold)
                        Text(
                            text = if (isAnswered) meta.scoreReveal else "? - ?",
                            color = NeonGreen,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(meta.awayTeam.get(lang), color = TextPrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = CardSurface),
            border = BorderStroke(1.dp, Color(0x2622F575))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(text = question.category.get(lang), color = NeonGreen, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = question.question.get(lang),
                    color = TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 28.sp
                )
            }
        }

        question.options.get(lang).forEachIndexed { idx, optionText ->
            val isRight = idx == question.correctIndex
            val isPicked = state.selectedOption == idx
            val bgColor = when {
                isAnswered && isRight -> Color(0xFF0E3320)
                isAnswered && isPicked && !isRight -> Color(0xFF331116)
                else -> CardSurface
            }
            val borderColor = when {
                isAnswered && isRight -> NeonGreen
                isAnswered && isPicked && !isRight -> Color(0xFFFF5C6C)
                else -> Color(0x2622F575)
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = !isAnswered) { onSelectOption(idx) },
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = bgColor),
                border = BorderStroke(if (isAnswered && (isRight || isPicked)) 2.dp else 1.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = listOf("A", "B", "C", "D").getOrElse(idx) { "" },
                        color = if (isAnswered && isRight) NeonGreen else TextMuted,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = optionText,
                        color = TextPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        AnimatedVisibility(visible = isAnswered) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isCorrect) Color(0xFF0C2619) else Color(0xFF281014)
                ),
                border = BorderStroke(1.dp, if (isCorrect) NeonGreen else Color(0xFFFF5C6C))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isCorrect) {
                            when (lang) {
                                AppLanguage.AR -> "إجابة صحيحة"
                                AppLanguage.FR -> "Bonne réponse"
                                AppLanguage.EN -> "Correct Answer"
                            }
                        } else {
                            when (lang) {
                                AppLanguage.AR -> "إجابة خاطئة"
                                AppLanguage.FR -> "Mauvaise réponse"
                                AppLanguage.EN -> "Incorrect Answer"
                            }
                        },
                        color = if (isCorrect) NeonGreen else Color(0xFFFF8893),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = question.explanation.get(lang),
                        color = TextPrimary,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Button(
                        onClick = onNext,
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NeonGreen,
                            contentColor = Color(0xFF04140B)
                        )
                    ) {
                        Text(
                            text = if (state.currentIndex + 1 >= state.activeQuestions.size) {
                                when (lang) {
                                    AppLanguage.AR -> "عرض النتيجة"
                                    AppLanguage.FR -> "Voir le résultat"
                                    AppLanguage.EN -> "View Summary"
                                }
                            } else {
                                when (lang) {
                                    AppLanguage.AR -> "السؤال التالي"
                                    AppLanguage.FR -> "Suivant"
                                    AppLanguage.EN -> "Next Question"
                                }
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}