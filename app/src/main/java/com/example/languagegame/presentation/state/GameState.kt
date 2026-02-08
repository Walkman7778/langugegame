package com.example.languagegame.presentation.state


import com.example.languagegame.domain.model.DifficultyLevel
import com.example.languagegame.domain.model.GameResult

data class GameState(
    val language: String = "en",
    val difficulty: DifficultyLevel = DifficultyLevel.MEDIUM,
    val score: Int = 0,
    val hintsRemaining: Int = 3,
    val timeRemaining: Int = 0,
    val currentExerciseIndex: Int = 0,
    val correctAnswers: Int = 0,
    val incorrectAnswers: Int = 0,
    val isTimeUp: Boolean = false,
    val isGameCompleted: Boolean = false,
    val gameResult: GameResult? = null,
    val totalTime: Long = 0,
    val startTime: Long = System.currentTimeMillis()
) {
    val totalExercises: Int = 10 // Константа для игры
    val progress: Float
        get() = if (totalExercises > 0) {
            currentExerciseIndex.toFloat() / totalExercises
        } else 0f

    val accuracy: Float
        get() {
            val total = correctAnswers + incorrectAnswers
            return if (total > 0) {
                correctAnswers.toFloat() / total
            } else 0f
        }
}