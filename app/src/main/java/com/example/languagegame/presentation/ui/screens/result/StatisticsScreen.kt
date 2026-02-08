package com.example.languagegame.presentation.ui.screens.result


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.languagegame.presentation.ui.components.cards.StatsCard
import com.example.languagegame.presentation.ui.theme.Typography
import com.example.languagegame.presentation.viewmodel.StatisticsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(
    navController: NavController,
    viewModel: StatisticsViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val statsState by viewModel.getOverallStats()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Статистика",
                        style = Typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Text(
                    text = "Общая статистика",
                    style = Typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    StatsCard(
                        title = "Всего очков",
                        value = statsState.totalScore.toString(),
                        color = MaterialTheme.colorScheme.primary
                    )

                    StatsCard(
                        title = "Точность",
                        value = String.format("%.1f%%", statsState.overallAccuracy),
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    StatsCard(
                        title = "Упражнений",
                        value = statsState.totalExercises.toString(),
                        color = Color(0xFFFF9800)
                    )

                    StatsCard(
                        title = "Языков",
                        value = statsState.languagesLearned.toString(),
                        color = Color(0xFF9C27B0)
                    )
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Детальная статистика",
                            style = Typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )

                        StatItem(
                            icon = Icons.Default.BarChart,
                            label = "Правильные ответы",
                            value = statsState.correctAnswers.toString(),
                            color = MaterialTheme.colorScheme.secondary
                        )

                        StatItem(
                            icon = Icons.Default.Leaderboard,
                            label = "Лучший результат",
                            value = statsState.bestScore.toString(),
                            color = MaterialTheme.colorScheme.primary
                        )

                        StatItem(
                            icon = Icons.Default.TrendingUp,
                            label = "Завершено",
                            value = String.format("%.1f%%", statsState.completionRate),
                            color = Color(0xFFFF9800)
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Статистика по языкам",
                    style = Typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }

            // Здесь можно добавить список языков с прогрессом
            items(5) { index ->
                LanguageProgressCard(
                    languageName = when (index) {
                        0 -> "Английский"
                        1 -> "Испанский"
                        2 -> "Французский"
                        3 -> "Немецкий"
                        else -> "Русский"
                    },
                    progress = when (index) {
                        0 -> 0.85f
                        1 -> 0.65f
                        2 -> 0.45f
                        3 -> 0.25f
                        else -> 0.95f
                    },
                    exercisesCompleted = when (index) {
                        0 -> 85
                        1 -> 45
                        2 -> 30
                        3 -> 15
                        else -> 95
                    }
                )
            }
        }
    }
}

@Composable
fun StatItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = color,
                modifier = Modifier.size(24.dp)
            )

            Text(
                text = label,
                style = Typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
            )
        }

        Text(
            text = value,
            style = Typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
            color = color
        )
    }
}

@Composable
fun LanguageProgressCard(
    languageName: String,
    progress: Float,
    exercisesCompleted: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = languageName,
                    style = Typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "$exercisesCompleted упр.",
                    style = Typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            Text(
                text = "${(progress * 100).toInt()}% завершено",
                style = Typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}