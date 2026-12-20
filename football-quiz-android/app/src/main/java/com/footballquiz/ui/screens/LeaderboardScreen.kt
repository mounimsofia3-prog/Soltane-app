package com.footballquiz.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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

private data class StandingRow(val name: String, val points: Int, val isPlayer: Boolean)

@Composable
fun LeaderboardScreen(state: QuizUiState) {
    val lang = state.language
    val rows = (listOf(
        StandingRow("Amine K.", 4850, false),
        StandingRow("Lucas M.", 3620, false),
        StandingRow("Youssef B.", 2450, false),
        StandingRow("Elena R.", 1680, false),
        StandingRow("Omar S.", 950, false),
        StandingRow(state.playerName, state.totalPoints, true)
    )).sortedByDescending { it.points }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = when (lang) {
                AppLanguage.AR -> "قائمة المتصدرين"
                AppLanguage.FR -> "Classement"
                AppLanguage.EN -> "Leaderboard"
            },
            color = TextPrimary,
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = when (lang) {
                AppLanguage.AR -> "يتم حفظ نقاطك محلياً على جهازك ومقارنتها بمعايير مرجعية."
                AppLanguage.FR -> "Scores locaux comparés à des paliers de référence."
                AppLanguage.EN -> "Local scores saved on device against static benchmark tiers."
            },
            color = TextMuted,
            fontSize = 13.sp
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            itemsIndexed(rows) { index, row ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (row.isPlayer) Color(0xFF0E2C1D) else CardSurface
                    ),
                    border = BorderStroke(1.dp, if (row.isPlayer) NeonGreen else Color(0x1F22F575))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "#${index + 1}",
                                color = if (index < 3) NeonGreen else TextMuted,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = if (row.isPlayer) "${row.name} (You)" else row.name,
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "${row.points} pts",
                            color = NeonGreen,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}