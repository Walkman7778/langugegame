package com.example.languagegame.presentation.ui.screens.language


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.languagegame.domain.model.DifficultyLevel
import com.example.languagegame.presentation.ui.components.buttons.PrimaryButton
import com.example.languagegame.presentation.ui.navigation.Screen
import com.example.languagegame.presentation.ui.theme.Typography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DifficultyScreen(
    navController: NavController,
    language: String,
    modifier: Modifier = Modifier
) {
    var selectedDifficulty by remember { mutableStateOf<DifficultyLevel?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Выбор сложности",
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Выберите уровень сложности:",
                style = Typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DifficultyCard(
                    level = DifficultyLevel.EASY,
                    title = "Легкий",
                    description = "• Скрыты отдельные буквы\n• Доступны подсказки\n• Больше времени на ответ",
                    icon = Icons.Default.CheckCircle,
                    color = Color(0xFF4CAF50),
                    isSelected = selectedDifficulty == DifficultyLevel.EASY,
                    onClick = { selectedDifficulty = DifficultyLevel.EASY }
                )

                DifficultyCard(
                    level = DifficultyLevel.MEDIUM,
                    title = "Средний",
                    description = "• Скрыты целые слова\n• Ограниченное время\n• Меньше подсказок",
                    icon = Icons.Default.Speed,
                    color = Color(0xFF2196F3),
                    isSelected = selectedDifficulty == DifficultyLevel.MEDIUM,
                    onClick = { selectedDifficulty = DifficultyLevel.MEDIUM }
                )

                DifficultyCard(
                    level = DifficultyLevel.HARD,
                    title = "Сложный",
                    description = "• Удалены целые фразы\n• Строгое ограничение времени\n• Подсказки недоступны",
                    icon = Icons.Default.Speed,
                    color = Color(0xFFF44336),
                    isSelected = selectedDifficulty == DifficultyLevel.HARD,
                    onClick = { selectedDifficulty = DifficultyLevel.HARD }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            PrimaryButton(
                text = "Начать игру",
                onClick = {
                    selectedDifficulty?.let { difficulty ->
                        navController.navigate(
                            Screen.Game.createRoute(language, difficulty.name)
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedDifficulty != null
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DifficultyCard(
    level: DifficultyLevel,
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                color.copy(alpha = 0.1f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = if (isSelected) {
            CardDefaults.outlinedCardBorder().copy(
                border = androidx.compose.foundation.BorderStroke(
                    2.dp,
                    color
                )
            )
        } else {
            CardDefaults.outlinedCardBorder()
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = color,
                modifier = Modifier.size(40.dp)
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = title,
                    style = Typography.titleLarge,
                    color = color,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = description,
                    style = Typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                )
            }

            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Выбрано",
                    tint = color,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}