package com.example.languagegame.domain.usecase

import com.example.languagegame.domain.model.UserStats
import com.example.languagegame.domain.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UpdateStatsUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke(
        userId: String,
        language: String,
        gameResult: GameResult,
        exerciseCount: Int = 1
    ) {
        withContext(Dispatchers.IO) {
            val currentStats = repository.getUserStats(userId, language)
                ?: UserStats(userId = userId, language = language)

            val updatedStats = currentStats.copy(
                totalExercises = currentStats.totalExercises + exerciseCount,
                completedExercises = currentStats.completedExercises +
                        if (gameResult.correctAnswers > 0) 1 else 0,
                correctAnswers = currentStats.correctAnswers + gameResult.correctAnswers,
                incorrectAnswers = currentStats.incorrectAnswers + gameResult.incorrectAnswers,
                totalScore = currentStats.totalScore + gameResult.score,
                bestScore = maxOf(currentStats.bestScore, gameResult.score),
                lastPlayed = System.currentTimeMillis()
            )

            repository.updateUserStats(updatedStats)
        }
    }
}