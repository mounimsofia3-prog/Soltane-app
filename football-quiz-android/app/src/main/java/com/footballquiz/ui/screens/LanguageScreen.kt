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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.footballquiz.ui.theme.CardSurface
import com.footballquiz.ui.theme.DeepPitch
import com.footballquiz.ui.theme.NeonGreen
import com.footballquiz.ui.theme.ObsidianBlack
import com.footballquiz.ui.theme.TextMuted
import com.footballquiz.ui.theme.TextPrimary

@Composable
fun LanguageScreen(
    selectedLanguage: AppLanguage,
    initialName: String,
    onConfirm: (AppLanguage, String) -> Unit
) {
    var chosen by remember { mutableStateOf(selectedLanguage) }
    var name by remember { mutableStateOf(initialName) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(DeepPitch, ObsidianBlack, Color(0xFF06110C)))
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_club_logo),
            contentDescription = "Football Quiz Logo",
            modifier = Modifier.size(72.dp)
        )
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "Football Quiz",
            color = TextPrimary,
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = "مسابقات كرة القدم",
            color = NeonGreen,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(28.dp))

        val options = listOf(
            Triple(AppLanguage.AR, "العربية", "RTL · Arabic"),
            Triple(AppLanguage.FR, "Français", "LTR · French"),
            Triple(AppLanguage.EN, "English", "LTR · English")
        )

        options.forEach { (lang, title, subtitle) ->
            val isSelected = chosen == lang
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable { chosen = lang },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) Color(0xFF0E2A1C) else CardSurface
                ),
                border = BorderStroke(
                    width = if (isSelected) 2.dp else 1.dp,
                    color = if (isSelected) NeonGreen else Color(0x2622F575)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = title, color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(text = subtitle, color = TextMuted, fontSize = 12.sp)
                    }
                    if (isSelected) {
                        Text(text = "✓", color = NeonGreen, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { if (it.length <= 24) name = it },
            singleLine = true,
            label = {
                Text(
                    when (chosen) {
                        AppLanguage.AR -> "اسم اللاعب"
                        AppLanguage.FR -> "Nom du joueur"
                        AppLanguage.EN -> "Player name"
                    }
                )
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = NeonGreen,
                unfocusedBorderColor = Color(0x3322F575),
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                focusedLabelColor = NeonGreen,
                unfocusedLabelColor = TextMuted
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { onConfirm(chosen, name.trim().ifEmpty { "Player" }) },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = NeonGreen,
                contentColor = Color(0xFF04140B)
            )
        ) {
            Text(
                text = when (chosen) {
                    AppLanguage.AR -> "دخول الملعب"
                    AppLanguage.FR -> "Entrer sur le terrain"
                    AppLanguage.EN -> "Enter Stadium"
                },
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}