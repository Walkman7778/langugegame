package com.example.languagegame.presentation.ui.components.cards


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.languagegame.presentation.ui.theme.Typography

@Composable
fun ExerciseCard(
    text: String,
    hiddenIndices: List<Int>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val words = text.split(" ")

            val annotatedString = buildAnnotatedString {
                words.forEachIndexed { index, word ->
                    if (hiddenIndices.contains(index)) {
                        // Скрываем слово или часть слова
                        val maskedWord = when {
                            word.length <= 2 -> "_".repeat(word.length)
                            word.length <= 4 -> "${word.first()}${"_".repeat(word.length - 1)}"
                            else -> "${word.take(2)}${"_".repeat(word.length - 2)}"
                        }

                        withStyle(
                            style = SpanStyle(
                                color = Color(0xFF2196F3),
                                fontWeight = FontWeight.Bold,
                                background = Color(0xFFE3F2FD)
                            )
                        ) {
                            append("$maskedWord ")
                        }
                    } else {
                        append("$word ")
                    }
                }
            }

            Text(
                text = annotatedString,
                style = Typography.headlineMedium,
                modifier = Modifier.fillMaxWidth(),
                lineHeight = 40.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Заполните пропущенные слова",
                style = Typography.bodyMedium,
                color = Color.Gray
            )
        }
    }
}