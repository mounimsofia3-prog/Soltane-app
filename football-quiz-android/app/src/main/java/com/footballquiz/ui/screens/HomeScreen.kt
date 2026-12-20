package com.footballquiz.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.footballquiz.R
import com.footballquiz.model.AppLanguage
import com.footballquiz.model.Difficulty
import com.footballquiz.ui.QuizUiState
import com.footballquiz.ui.theme.CardSurface
import com.footballquiz.ui.theme.DeepPitch
import com.footballquiz.ui.theme.NeonGreen
import com.footballquiz.ui.theme.ObsidianBlack
import com.footballquiz.ui.theme.TextMuted
import com.footballquiz.ui.theme.TextPrimary

@Composable
fun HomeScreen(
    state: QuizUiState,
    onDifficultyChange: (Difficulty) -> Unit,
    onStartTrivia: () -> Unit,
    onStartMatch: () -> Unit,
    onStartDaily: () -> Unit
) {
    val lang = state.language
    val accuracy = if (state.totalAnswered > 0) {
        (state.totalCorrect * 100) / state.totalAnswered
    } else 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepPitch, ObsidianBlack)))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Brand Row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_club_logo),
                contentDescription = "Football Quiz",
                modifier = Modifier.size(44.dp)
            )
            Column {
                Text(
                    text = when (lang) {
                        AppLanguage.AR -> "مسابقات كرة القدم"
                        AppLanguage.FR -> "Football Quiz"
                        AppLanguage.EN -> "Football Quiz"
                    },
                    color = TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = state.playerName,
                    color = NeonGreen,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Hero Action Card
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0A2016)),
            border = BorderStroke(1.dp, Color(0x3322F575))
        ) {
            Column(modifier = Modifier.padding(22.dp)) {
                Text(
                    text = when (lang) {
                        AppLanguage.AR -> "اختبر ثقافتك الكروية الآن"
                        AppLanguage.FR -> "Testez votre culture foot"
                        AppLanguage.EN -> "Prove your football IQ"
                    },
                    color = TextPrimary,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 32.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when (lang) {
                        AppLanguage.AR -> "36 سؤالاً أصلياً، مباريات تاريخية حقيقية، وتحديات يومية."
                        AppLanguage.FR -> "36 questions originales, scores historiques et défis quotidiens."
                        AppLanguage.EN -> "36 original questions, historic match scores, and daily challenges."
                    },
                    color = TextMuted,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(18.dp))
                Button(
                    onClick = onStartTrivia,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonGreen,
                        contentColor = Color(0xFF04140B)
                    )
                ) {
                    Text(
                        text = when (lang) {
                            AppLanguage.AR -> "ابدأ مسابقة المعلومات"
                            AppLanguage.FR -> "Lancer le quiz trivia"
                            AppLanguage.EN -> "Start Trivia Quiz"
                        },
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onStartMatch,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Color(0x5522F575))
                ) {
                    Text(
                        text = when (lang) {
                            AppLanguage.AR -> "اختبار المباريات والنتائج"
                            AppLanguage.FR -> "Quiz des matchs historiques"
                            AppLanguage.EN -> "Match Results Quiz"
                        },
                        color = TextPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        // Difficulty Selector
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Difficulty.entries.forEach { diff ->
                val active = state.selectedDifficulty == diff
                val label = when (diff) {
                    Difficulty.EASY -> when (lang) {
                        AppLanguage.AR -> "سهل"
                        AppLanguage.FR -> "Facile"
                        AppLanguage.EN -> "Easy"
                    }
                    Difficulty.MEDIUM -> when (lang) {
                        AppLanguage.AR -> "متوسط"
                        AppLanguage.FR -> "Moyen"
                        AppLanguage.EN -> "Medium"
                    }
                    Difficulty.HARD -> when (lang) {
                        AppLanguage.AR -> "صعب"
                        AppLanguage.FR -> "Difficile"
                        AppLanguage.EN -> "Hard"
                    }
                }
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onDifficultyChange(diff) },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (active) NeonGreen else CardSurface
                    ),
                    border = BorderStroke(1.dp, if (active) NeonGreen else Color(0x2222F575))
                ) {
                    BoxLabel(
                        text = label,
                        color = if (active) Color(0xFF04140B) else TextPrimary
                    )
                }
            }
        }

        // Local Stats Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StatTile(
                modifier = Modifier.weight(1f),
                label = when (lang) {
                    AppLanguage.AR -> "النقاط"
                    AppLanguage.FR -> "Points"
                    AppLanguage.EN -> "Points"
                },
                value = state.totalPoints.toString(),
                highlight = true
            )
            StatTile(
                modifier = Modifier.weight(1f),
                label = when (lang) {
                    AppLanguage.AR -> "الدقة"
                    AppLanguage.FR -> "Précision"
                    AppLanguage.EN -> "Accuracy"
                },
                value = "$accuracy%"
            )
            StatTile(
                modifier = Modifier.weight(1f),
                label = when (lang) {
                    AppLanguage.AR -> "السلسلة"
                    AppLanguage.FR -> "Série"
                    AppLanguage.EN -> "Streak"
                },
                value = state.bestStreak.toString()
            )
        }

        // Daily Challenge Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = CardSurface),
            border = BorderStroke(1.dp, Color(0x3322F575))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = when (lang) {
                        AppLanguage.AR -> "التحدي اليومي"
                        AppLanguage.FR -> "Défi quotidien"
                        AppLanguage.EN -> "Daily Challenge"
                    },
                    color = NeonGreen,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = when (lang) {
                        AppLanguage.AR -> "5 أسئلة يومية مختارة بمكافأة نقاط إضافية."
                        AppLanguage.FR -> "5 questions du jour avec bonus de points."
                        AppLanguage.EN -> "5 curated questions every day with bonus points."
                    },
                    color = TextMuted,
                    fontSize = 13.sp
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onStartDaily,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonGreen,
                        contentColor = Color(0xFF04140B)
                    )
                ) {
                    Text(
                        text = when (lang) {
                            AppLanguage.AR -> "العب تحدي اليوم"
                            AppLanguage.FR -> "Jouer le défi"
                            AppLanguage.EN -> "Play Daily"
                        },
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun BoxLabel(text: String, color: Color) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = text, color = color, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}

@Composable
private fun StatTile(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    highlight: Boolean = false
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        border = BorderStroke(1.dp, Color(0x1F22F575))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(text = label, color = TextMuted, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                color = if (highlight) NeonGreen else TextPrimary,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}