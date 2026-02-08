package com.example.languagegame.domain.usecase


import com.example.languagegame.domain.model.Exercise
import com.example.languagegame.domain.model.GameResult
import com.example.languagegame.utils.helpers.ScoreCalculator
import javax.inject.Inject

class CalculateScoreUseCase @Inject constructor(
    private val calculator: ScoreCalculator
) {
    fun checkAnswer(
        exercise: Exercise,
        userAnswer: String
    ): Boolean {
        return calculator.checkAnswer(exercise, userAnswer)
    }

    fun calculateScore(
        exercise: Exercise,
        isCorrect: Boolean,
        timeRemaining: Int,
        hintsUsed: Int,
        difficultyMultiplier: Float = 1.0f
    ): Int {
        return calculator.calculateScore(
            exercise = exercise,
            isCorrect = isCorrect,
            timeRemaining = timeRemaining,
            hintsUsed = hintsUsed,
            difficultyMultiplier = difficultyMultiplier
        )
    }

    fun calculateGameResult(
        score: Int,
        correctAnswers: Int,
        incorrectAnswers: Int,
        totalTime: Long,
        hintsUsed: Int,
        totalExercises: Int
    ): GameResult {
        val accuracy = if (totalExercises > 0) {
            (correctAnswers.toDouble() / totalExercises) * 100
        } else 0.0

        val timeRatio = if (totalTime > 0) {
            (totalExercises * 60.0) / totalTime
        } else 1.0

        val stars = GameResult.calculateStars(accuracy, timeRatio)

        return GameResult(
            score = score,
            correctAnswers = correctAnswers,
            incorrectAnswers = incorrectAnswers,
            totalTime = totalTime,
            hintsUsed = hintsUsed,
            stars = stars,
            accuracy = accuracy
        )
    }
}