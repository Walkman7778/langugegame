package com.example.languagegame.presentation.viewmodel


import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.languagegame.domain.model.DifficultyLevel
import com.example.languagegame.domain.model.Exercise
import com.example.languagegame.domain.model.GameResult
import com.example.languagegame.domain.usecase.CalculateScoreUseCase
import com.example.languagegame.domain.usecase.GenerateExerciseUseCase
import com.example.languagegame.domain.usecase.UpdateStatsUseCase
import com.example.languagegame.presentation.state.GameState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val generateExerciseUseCase: GenerateExerciseUseCase,
    private val calculateScoreUseCase: CalculateScoreUseCase,
    private val updateStatsUseCase: UpdateStatsUseCase
) : ViewModel() {

    private val language: String = savedStateHandle["language"] ?: "en"
    private val difficulty: DifficultyLevel = DifficultyLevel.fromString(
        savedStateHandle["difficulty"] ?: "MEDIUM"
    )

    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private val _currentExercise = MutableStateFlow<Exercise?>(null)
    val currentExercise: StateFlow<Exercise?> = _currentExercise.asStateFlow()

    private var timerJob: Job? = null
    private var startTime: Long = 0

    init {
        startNewGame()
    }

    fun startNewGame() {
        viewModelScope.launch {
            _gameState.value = GameState(
                language = language,
                difficulty = difficulty,
                startTime = System.currentTimeMillis()
            )

            loadNextExercise()
            startTime = System.currentTimeMillis()
        }
    }

    private suspend fun loadNextExercise() {
        val exercise = generateExerciseUseCase(language, difficulty)
        _currentExercise.value = exercise

        _gameState.update { state ->
            state.copy(
                currentExerciseIndex = state.currentExerciseIndex + 1,
                timeRemaining = exercise.timeLimit
            )
        }

        startTimer()
    }

    fun submitAnswer(answer: String) {
        val exercise = _currentExercise.value ?: return
        val currentState = _gameState.value

        val isCorrect = calculateScoreUseCase.checkAnswer(exercise, answer)
        val score = calculateScoreUseCase.calculateScore(
            exercise = exercise,
            isCorrect = isCorrect,
            timeRemaining = currentState.timeRemaining,
            hintsUsed = 3 - currentState.hintsRemaining,
            difficultyMultiplier = when (difficulty) {
                DifficultyLevel.EASY -> 1.0f
                DifficultyLevel.MEDIUM -> 1.5f
                DifficultyLevel.HARD -> 2.0f
            }
        )

        _gameState.update { state ->
            state.copy(
                score = state.score + score,
                correctAnswers = if (isCorrect) state.correctAnswers + 1 else state.correctAnswers,
                incorrectAnswers = if (!isCorrect) state.incorrectAnswers + 1 else state.incorrectAnswers
            )
        }

        if (_gameState.value.currentExerciseIndex >= 10) { // 10 упражнений в игре
            finishGame()
        } else {
            viewModelScope.launch {
                loadNextExercise()
            }
        }
    }

    fun useHint() {
        _gameState.update { state ->
            if (state.hintsRemaining > 0) {
                state.copy(hintsRemaining = state.hintsRemaining - 1)
            } else {
                state
            }
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_gameState.value.timeRemaining > 0) {
                delay(1000)
                _gameState.update { state ->
                    state.copy(timeRemaining = state.timeRemaining - 1)
                }
            }
            // Time's up
            onTimeUp()
        }
    }

    private fun onTimeUp() {
        _gameState.update { state ->
            state.copy(
                incorrectAnswers = state.incorrectAnswers + 1,
                isTimeUp = true
            )
        }

        viewModelScope.launch {
            delay(1000) // Пауза перед следующим упражнением
            if (_gameState.value.currentExerciseIndex < 10) {
                loadNextExercise()
            } else {
                finishGame()
            }
        }
    }

    private fun finishGame() {
        timerJob?.cancel()

        val currentState = _gameState.value
        val totalTime = System.currentTimeMillis() - startTime

        val gameResult = calculateScoreUseCase.calculateGameResult(
            score = currentState.score,
            correctAnswers = currentState.correctAnswers,
            incorrectAnswers = currentState.incorrectAnswers,
            totalTime = totalTime,
            hintsUsed = 3 - currentState.hintsRemaining,
            totalExercises = 10
        )

        _gameState.update { state ->
            state.copy(
                isGameCompleted = true,
                gameResult = gameResult,
                totalTime = totalTime
            )
        }

        // Сохраняем статистику
        viewModelScope.launch {
            // Здесь нужно получить userId, например из MainViewModel
            updateStatsUseCase(
                userId = "current_user_id", // В реальном приложении получить из сессии
                language = language,
                gameResult = gameResult,
                exerciseCount = 10
            )
        }
    }

    fun restartGame() {
        startNewGame()
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}