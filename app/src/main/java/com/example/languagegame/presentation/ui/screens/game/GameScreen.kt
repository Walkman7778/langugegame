package com.example.languagegame.presentation.ui.screens.game


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.languagegame.presentation.ui.components.cards.ExerciseCard
import com.example.languagegame.presentation.ui.components.dialogs.HintDialog
import com.example.languagegame.presentation.ui.components.dialogs.ResultDialog
import com.example.languagegame.presentation.ui.components.indicators.HintCounter
import com.example.languagegame.presentation.ui.components.indicators.ScoreIndicator
import com.example.languagegame.presentation.ui.components.indicators.TimerIndicator
import com.example.languagegame.presentation.ui.components.inputs.GameInputField
import com.example.languagegame.presentation.ui.components.inputs.WordSelector
import com.example.languagegame.presentation.ui.navigation.Screen
import com.example.languagegame.presentation.ui.theme.Typography
import com.example.languagegame.presentation.viewmodel.GameViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    navController: NavController,
    viewModel: GameViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val gameState by viewModel.gameState.collectAsStateWithLifecycle()
    val currentExercise by viewModel.currentExercise.collectAsStateWithLifecycle()

    var showHintDialog by remember { mutableStateOf(false) }
    var userAnswer by remember { mutableStateOf("") }

    // Проверяем завершение игры
    LaunchedEffect(gameState.isGameCompleted) {
        if (gameState.isGameCompleted) {
            delay(1000) // Небольшая задержка перед показом результатов
        }
    }

    // Показываем диалог результатов
    if (gameState.isGameCompleted && gameState.gameResult != null) {
        ResultDialog(
            score = gameState.score,
            correctAnswers = gameState.correctAnswers,
            totalQuestions = gameState.totalExercises,
            timeSpent = gameState.totalTime,
            stars = gameState.gameResult.stars,
            onDismiss = {
                navController.popBackStack(Screen.LanguageSelection.route, false)
            },
            onPlayAgain = {
                viewModel.restartGame()
            }
        )
    }

    // Диалог подсказки
    if (showHintDialog) {
        HintDialog(
            hintText = currentExercise?.originalText?.take(50) + "...",
            onDismiss = { showHintDialog = false },
            onUseHint = {
                viewModel.useHint()
                showHintDialog = false
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Упражнение ${gameState.currentExerciseIndex}/${gameState.totalExercises}",
                        style = Typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                },
                actions = {
                    ScoreIndicator(score = gameState.score)

                    Spacer(modifier = Modifier.width(8.dp))

                    HintCounter(
                        hintsRemaining = gameState.hintsRemaining,
                        onHintClick = {
                            if (gameState.hintsRemaining > 0) {
                                showHintDialog = true
                            }
                        }
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    TimerIndicator(
                        timeRemaining = gameState.timeRemaining,
                        totalTime = currentExercise?.timeLimit ?: 60
                    )
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Прогресс
            LinearProgressIndicator(
                progress = gameState.progress,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.primary
            )

            // Текущее упражнение
            currentExercise?.let { exercise ->
                ExerciseCard(
                    text = exercise.maskedText,
                    hiddenIndices = exercise.hiddenIndices,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Варианты ответов (если есть)
                exercise.possibleAnswers?.let { possibleAnswers ->
                    WordSelector(
                        words = possibleAnswers,
                        selectedWord = userAnswer,
                        onWordSelected = { answer ->
                            userAnswer = answer
                        },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }

                // Поле ввода
                GameInputField(
                    value = userAnswer,
                    onValueChange = { userAnswer = it },
                    onAnswerSubmit = {
                        if (userAnswer.isNotEmpty()) {
                            viewModel.submitAnswer(userAnswer)
                            userAnswer = ""
                        }
                    },
                    placeholder = "Введите пропущенное слово...",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    enabled = !gameState.isTimeUp
                )
            } ?: run {
                // Загрузка
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Статистика текущей игры
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatItem(
                    label = "Правильно",
                    value = gameState.correctAnswers.toString(),
                    color = MaterialTheme.colorScheme.secondary
                )

                StatItem(
                    label = "Неправильно",
                    value = gameState.incorrectAnswers.toString(),
                    color = MaterialTheme.colorScheme.error
                )

                StatItem(
                    label = "Точность",
                    value = "${(gameState.accuracy * 100).toInt()}%",
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun StatItem(
    label: String,
    value: String,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = Typography.titleLarge.copy(
                fontWeight = FontWeight.Bold
            ),
            color = color
        )

        Text(
            text = label,
            style = Typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}