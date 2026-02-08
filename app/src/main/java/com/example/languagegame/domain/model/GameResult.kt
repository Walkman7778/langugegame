package com.example.languagegame.domain.model


data class GameResult(
    val score: Int,
    val correctAnswers: Int,
    val incorrectAnswers: Int,
    val totalTime: Long,
    val hintsUsed: Int,
    val stars: Int,
    val accuracy: Double,
    val completedAt: Long = System.currentTimeMillis()
) {
    companion object {
        fun calculateStars(accuracy: Double, timeRatio: Double): Int {
            return when {
                accuracy >= 90 && timeRatio >= 0.8 -> 3
                accuracy >= 70 && timeRatio >= 0.6 -> 2
                accuracy >= 50 -> 1
                else -> 0
            }
        }
    }
}