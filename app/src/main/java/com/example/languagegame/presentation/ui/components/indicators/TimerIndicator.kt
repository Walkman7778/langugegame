package com.example.languagegame.presentation.ui.components.indicators


import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.languagegame.presentation.ui.theme.ErrorColor
import com.example.languagegame.presentation.ui.theme.SuccessColor
import com.example.languagegame.presentation.ui.theme.WarningColor
import kotlinx.coroutines.delay
import java.util.concurrent.TimeUnit

@Composable
fun TimerIndicator(
    timeRemaining: Int,
    totalTime: Int = 60,
    modifier: Modifier = Modifier
) {
    val progress = if (totalTime > 0) {
        timeRemaining.toFloat() / totalTime
    } else 1f

    val color = when {
        progress > 0.5 -> SuccessColor
        progress > 0.2 -> WarningColor
        else -> ErrorColor
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = progress,
                modifier = Modifier.size(48.dp),
                color = color,
                strokeWidth = 4.dp,
                strokeCap = StrokeCap.Round
            )

            Text(
                text = formatTime(timeRemaining),
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                ),
                color = color
            )
        }

        Text(
            text = "Осталось",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

private fun formatTime(seconds: Int): String {
    val minutes = TimeUnit.SECONDS.toMinutes(seconds.toLong())
    val remainingSeconds = seconds - TimeUnit.MINUTES.toSeconds(minutes).toInt()

    return if (minutes > 0) {
        String.format("%02d:%02d", minutes, remainingSeconds)
    } else {
        String.format("%02d", remainingSeconds)
    }
}