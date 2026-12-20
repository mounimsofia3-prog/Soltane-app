package com.footballquiz.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun SettingsScreen(
    state: QuizUiState,
    onLanguageChange: (AppLanguage) -> Unit,
    onNameSave: (String) -> Unit,
    onSoundToggle: () -> Unit,
    onAnimationsToggle: () -> Unit,
    onTimerToggle: () -> Unit,
    onResetProgress: () -> Unit
) {
    val lang = state.language
    var editedName by remember(state.playerName) { mutableStateOf(state.playerName) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = when (lang) {
                AppLanguage.AR -> "الإعدادات"
                AppLanguage.FR -> "Paramètres"
                AppLanguage.EN -> "Settings"
            },
            color = TextPrimary,
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardSurface),
            border = BorderStroke(1.dp, Color(0x2622F575))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = when (lang) {
                        AppLanguage.AR -> "اللغة"
                        AppLanguage.FR -> "Langue"
                        AppLanguage.EN -> "Language"
                    },
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(
                        AppLanguage.AR to "العربية",
                        AppLanguage.FR to "Français",
                        AppLanguage.EN to "English"
                    ).forEach { (code, label) ->
                        val active = lang == code
                        Button(
                            onClick = { onLanguageChange(code) },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (active) NeonGreen else Color(0xFF060C09),
                                contentColor = if (active) Color(0xFF04140B) else TextPrimary
                            )
                        ) {
                            Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardSurface),
            border = BorderStroke(1.dp, Color(0x2622F575))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ToggleRow(
                    title = when (lang) {
                        AppLanguage.AR -> "المؤثرات الصوتية"
                        AppLanguage.FR -> "Effets sonores"
                        AppLanguage.EN -> "Sound Effects"
                    },
                    checked = state.soundEnabled,
                    onCheckedChange = { onSoundToggle() }
                )
                ToggleRow(
                    title = when (lang) {
                        AppLanguage.AR -> "الحركات والتأثيرات"
                        AppLanguage.FR -> "Animations"
                        AppLanguage.EN -> "Animations"
                    },
                    checked = state.animationsEnabled,
                    onCheckedChange = { onAnimationsToggle() }
                )
                ToggleRow(
                    title = when (lang) {
                        AppLanguage.AR -> "مؤقت 15 ثانية"
                        AppLanguage.FR -> "Minuteur 15s"
                        AppLanguage.EN -> "15s Timer"
                    },
                    checked = state.timerEnabled,
                    onCheckedChange = { onTimerToggle() }
                )
            }
        }

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardSurface),
            border = BorderStroke(1.dp, Color(0x2622F575))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = editedName,
                    onValueChange = { if (it.length <= 24) editedName = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("Player Name") }
                )
                Button(
                    onClick = { onNameSave(editedName.trim().ifEmpty { "Player" }) },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonGreen,
                        contentColor = Color(0xFF04140B)
                    )
                ) {
                    Text("Save Name", fontWeight = FontWeight.Bold)
                }
            }
        }

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardSurface),
            border = BorderStroke(1.dp, Color(0x2622F575))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Live Match API: Unconfigured", color = TextPrimary, fontWeight = FontWeight.Bold)
                Text(
                    "Connect an authorized football data provider in LiveMatchRepository.kt. No live scores are invented.",
                    color = TextMuted,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text("Google AdMob: Test Unit IDs Ready", color = TextPrimary, fontWeight = FontWeight.Bold)
                Text(
                    "Replace test IDs in AdManager.kt before publishing your signed AAB to Google Play.",
                    color = TextMuted,
                    fontSize = 12.sp
                )
            }
        }

        OutlinedButton(
            onClick = onResetProgress,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color(0x66FF5C6C))
        ) {
            Text(
                text = when (lang) {
                    AppLanguage.AR -> "إعادة ضبط التقدم المحلي"
                    AppLanguage.FR -> "Réinitialiser la progression"
                    AppLanguage.EN -> "Reset Local Progress"
                },
                color = Color(0xFFFF8893),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ToggleRow(
    title: String,
    checked: Boolean,
    onCheckedChange: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        Switch(
            checked = checked,
            onCheckedChange = { onCheckedChange() },
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color(0xFF04140B),
                checkedTrackColor = NeonGreen
            )
        )
    }
}