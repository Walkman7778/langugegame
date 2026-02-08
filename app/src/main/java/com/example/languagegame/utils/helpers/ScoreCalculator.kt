package com.example.languagegame.utils.helpers


import com.example.languagegame.domain.model.DifficultyLevel
import com.example.languagegame.domain.model.Exercise
import com.example.languagegame.utils.constants.GameConstants
import kotlin.math.max

class ScoreCalculator {

    fun checkAnswer(exercise: Exercise, userAnswer: String): Boolean {
        val correctAnswers = getCorrectAnswers(exercise)
        return correctAnswers.any { correctAnswer ->
            calculateSimilarity(userAnswer, correctAnswer) >= GameConstants.MIN_SIMILARITY_FOR_CORRECT
        }
    }

    fun calculateScore(
        exercise: Exercise,
        isCorrect: Boolean,
        timeRemaining: Int,
        hintsUsed: Int,
        difficultyMultiplier: Float = 1.0f
    ): Int {
        if (!isCorrect) return 0

        var score = GameConstants.BASE_SCORE_PER_WORD * exercise.hiddenIndices.size

        // Бонус за время
        val timeBonus = calculateTimeBonus(timeRemaining, exercise.timeLimit)
        score += timeBonus

        // Штраф за подсказки
        val hintPenalty = hintsUsed * GameConstants.HINT_PENALTY
        score = max(0, score - hintPenalty)

        // Множитель сложности
        score = (score * difficultyMultiplier).toInt()

        return score
    }

    fun calculatePartialScore(
        userAnswer: String,
        correctAnswer: String,
        timeRemaining: Int,
        totalTime: Int
    ): Int {
        val similarity = calculateSimilarity(userAnswer, correctAnswer)
        if (similarity < GameConstants.PARTIAL_CREDIT_THRESHOLD) return 0

        var score = (GameConstants.BASE_SCORE_PER_WORD * similarity).toInt()

        // Бонус за время (пропорционально схожести)
        val timeBonus = (calculateTimeBonus(timeRemaining, totalTime) * similarity).toInt()
        score += timeBonus

        return score
    }

    private fun getCorrectAnswers(exercise: Exercise): List<String> {
        val words = exercise.originalText.split(" ")
        return exercise.hiddenIndices.mapNotNull { index ->
            if (index < words.size) words[index] else null
        }
    }

    private fun calculateTimeBonus(timeRemaining: Int, totalTime: Int): Int {
        if (totalTime <= 0) return 0
        val timeRatio = timeRemaining.toFloat() / totalTime
        return (timeRatio * GameConstants.BASE_SCORE_PER_WORD * GameConstants.TIME_BONUS_MULTIPLIER).toInt()
    }

    private fun calculateSimilarity(answer1: String, answer2: String): Double {
        val normalized1 = answer1.lowercase().replace(Regex("[^a-zа-яё]"), "")
        val normalized2 = answer2.lowercase().replace(Regex("[^a-zа-яё]"), "")

        if (normalized1 == normalized2) return 1.0

        val maxLength = maxOf(normalized1.length, normalized2.length)
        if (maxLength == 0) return 0.0

        val distance = levenshteinDistance(normalized1, normalized2)
        return 1.0 - distance.toDouble() / maxLength
    }

    private fun levenshteinDistance(s1: String, s2: String): Int {
        if (s1 == s2) return 0
        if (s1.isEmpty()) return s2.length
        if (s2.isEmpty()) return s1.length

        val v0 = IntArray(s2.length + 1)
        val v1 = IntArray(s2.length + 1)

        for (i in v0.indices) v0[i] = i

        for (i in s1.indices) {
            v1[0] = i + 1

            for (j in s2.indices) {
                val cost = if (s1[i] == s2[j]) 0 else 1
                v1[j + 1] = minOf(
                    v1[j] + 1,
                    v0[j + 1] + 1,
                    v0[j] + cost
                )
            }

            for (j in v0.indices) v0[j] = v1[j]
        }

        return v1[s2.length]
    }

    fun calculateExperience(
        score: Int,
        difficulty: DifficultyLevel,
        perfectGame: Boolean = false,
        streak: Int = 0
    ): Int {
        var exp = score / 10 // 10 очков = 1 опыт

        // Множитель сложности
        exp = when (difficulty) {
            DifficultyLevel.EASY -> (exp * 0.8).toInt()
            DifficultyLevel.MEDIUM -> exp
            DifficultyLevel.HARD -> (exp * 1.2).toInt()
        }

        // Бонус за идеальную игру
        if (perfectGame) exp += 50

        // Бонус за серию
        exp += streak * 5

        return max(1, exp) // Минимум 1 опыт
    }

    fun calculateLevel(experience: Int): Pair<Int, Int> {
        var level = 1
        var expNeeded = GameConstants.EXP_MULTIPLIER_PER_LEVEL
        var currentExp = experience

        while (currentExp >= expNeeded && level < GameConstants.MAX_LEVEL) {
            currentExp -= expNeeded
            level++
            expNeeded = level * GameConstants.EXP_MULTIPLIER_PER_LEVEL
        }

        return Pair(level, expNeeded)
    }

    fun calculateStars(accuracy: Double, timeEfficiency: Double): Int {
        val combinedScore = (accuracy + timeEfficiency) / 2

        return when {
            combinedScore >= 0.9 -> 3
            combinedScore >= 0.7 -> 2
            combinedScore >= 0.5 -> 1
            else -> 0
        }
    }
}