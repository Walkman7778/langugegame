package com.example.languagegame.domain.model


/**
 * Подробная статистика пользователя
 */
data class UserStats(
    val userId: String,
    val username: String,
    val totalExercisesCompleted: Int = 0,
    val totalScore: Int = 0,
    val currentLevel: Int = 1,
    val currentExperience: Int = 0,
    val experienceToNextLevel: Int = 1000,
    val averageAccuracy: Double = 0.0,
    val favoriteLanguage: String = "English",
    val learningLanguages: List<String> = emptyList(),
    val daysStreak: Int = 0,
    val maxStreak: Int = 0,
    val lastActiveDate: Long = System.currentTimeMillis(),
    val exercisesByDifficulty: Map<DifficultyLevel, ExerciseStats> = emptyMap(),
    val exercisesByCategory: Map<String, CategoryStats> = emptyMap(),
    val dailyProgress: Map<Long, DailyProgress> = emptyMap(), // key = date in days since epoch
    val achievements: List<Achievement> = emptyList()
) {
    // Вычисляемое свойство для процентного прогресса уровня
    val levelProgressPercentage: Double
        get() = if (currentLevel == 1) {
            currentExperience.toDouble() / 1000.0
        } else {
            (currentExperience - (currentLevel - 1) * 1000).toDouble() /
                    (currentLevel * 1000 - (currentLevel - 1) * 1000).toDouble()
        }

    // Общее время, потраченное на обучение (в минутах)
    val totalLearningTime: Long
        get() = dailyProgress.values.sumOf { it.learningTimeMinutes }

    // Самый продуктивный день
    val mostProductiveDay: DailyProgress?
        get() = dailyProgress.values.maxByOrNull { it.exercisesCompleted }

    // Процент корректных ответов по сложности
    fun getAccuracyByDifficulty(difficulty: DifficultyLevel): Double {
        return exercisesByDifficulty[difficulty]?.accuracy ?: 0.0
    }

    // Процент корректных ответов по категории
    fun getAccuracyByCategory(category: String): Double {
        return exercisesByCategory[category]?.accuracy ?: 0.0
    }
}

/**
 * Статистика по упражнениям определенной сложности
 */
data class ExerciseStats(
    val difficulty: DifficultyLevel,
    val totalAttempted: Int = 0,
    val totalCorrect: Int = 0,
    val totalTimeSpent: Long = 0, // в секундах
    val averageTimePerExercise: Double = 0.0
) {
    val accuracy: Double
        get() = if (totalAttempted > 0) {
            totalCorrect.toDouble() / totalAttempted.toDouble() * 100.0
        } else {
            0.0
        }

    fun updateStats(isCorrect: Boolean, timeSpent: Long): ExerciseStats {
        val newAttempted = totalAttempted + 1
        val newCorrect = if (isCorrect) totalCorrect + 1 else totalCorrect
        val newTotalTime = totalTimeSpent + timeSpent

        return copy(
            totalAttempted = newAttempted,
            totalCorrect = newCorrect,
            totalTimeSpent = newTotalTime,
            averageTimePerExercise = newTotalTime.toDouble() / newAttempted.toDouble()
        )
    }
}

/**
 * Статистика по категориям упражнений
 */
data class CategoryStats(
    val categoryName: String,
    val totalExercises: Int = 0,
    val completedExercises: Int = 0,
    val totalAttempts: Int = 0,
    val correctAttempts: Int = 0
) {
    val completionRate: Double
        get() = if (totalExercises > 0) {
            completedExercises.toDouble() / totalExercises.toDouble() * 100.0
        } else {
            0.0
        }

    val accuracy: Double
        get() = if (totalAttempts > 0) {
            correctAttempts.toDouble() / totalAttempts.toDouble() * 100.0
        } else {
            0.0
        }
}

/**
 * Прогресс за день
 */
data class DailyProgress(
    val date: Long, // timestamp дня
    val exercisesCompleted: Int = 0,
    val learningTimeMinutes: Long = 0,
    val scoreEarned: Int = 0,
    val accuracy: Double = 0.0,
    val completedCategories: List<String> = emptyList()
)

/**
 * Достижение пользователя
 */
data class Achievement(
    val id: String,
    val name: String,
    val description: String,
    val iconUrl: String? = null,
    val unlockedAt: Long? = null,
    val progress: Double = 0.0, // от 0.0 до 1.0
    val isUnlocked: Boolean = false,
    val requirement: AchievementRequirement
)

/**
 * Тип требования для достижения
 */
sealed class AchievementRequirement {
    data class CompleteExercises(val count: Int) : AchievementRequirement()
    data class ReachLevel(val level: Int) : AchievementRequirement()
    data class MaintainStreak(val days: Int) : AchievementRequirement()
    data class MasterCategory(val category: String, val accuracy: Double) : AchievementRequirement()
    data class ScorePoints(val points: Int) : AchievementRequirement()
}

// Функции-расширения для конвертации
fun User.toStats(): UserStats {
    return UserStats(
        userId = this.id,
        username = this.username,
        totalExercisesCompleted = this.completedExercises.size,
        totalScore = this.score,
        currentLevel = this.level,
        currentExperience = this.experience,
        experienceToNextLevel = this.experienceToNextLevel,
        daysStreak = this.dailyStreak,
        lastActiveDate = this.lastActiveDate,
        favoriteLanguage = this.preferredLanguage
    )
}

// Функция для обновления статистики после выполнения упражнения
fun UserStats.updateAfterExercise(
    exercise: Exercise,
    isCorrect: Boolean,
    timeSpent: Long // в секундах
): UserStats {
    // Обновляем статистику по сложности
    val currentDifficultyStats = exercisesByDifficulty[exercise.difficulty]
        ?: ExerciseStats(difficulty = exercise.difficulty)
    val updatedDifficultyStats = currentDifficultyStats.updateStats(isCorrect, timeSpent)

    val newExercisesByDifficulty = exercisesByDifficulty.toMutableMap()
    newExercisesByDifficulty[exercise.difficulty] = updatedDifficultyStats

    // Обновляем статистику по категориям
    val currentCategoryStats = exercisesByCategory[exercise.category]
        ?: CategoryStats(categoryName = exercise.category)
    val updatedCategoryStats = currentCategoryStats.copy(
        totalAttempts = currentCategoryStats.totalAttempts + 1,
        correctAttempts = if (isCorrect) currentCategoryStats.correctAttempts + 1
        else currentCategoryStats.correctAttempts
    )

    val newExercisesByCategory = exercisesByCategory.toMutableMap()
    newExercisesByCategory[exercise.category] = updatedCategoryStats

    // Обновляем ежедневный прогресс
    val today = System.currentTimeMillis() / (24 * 60 * 60 * 1000) // дни с эпохи
    val currentDailyProgress = dailyProgress[today]
        ?: DailyProgress(date = today)
    val updatedDailyProgress = currentDailyProgress.copy(
        exercisesCompleted = currentDailyProgress.exercisesCompleted + 1,
        learningTimeMinutes = currentDailyProgress.learningTimeMinutes + (timeSpent / 60),
        scoreEarned = currentDailyProgress.scoreEarned + (if (isCorrect) exercise.difficulty.points else 0)
    )

    val newDailyProgress = dailyProgress.toMutableMap()
    newDailyProgress[today] = updatedDailyProgress

    return this.copy(
        totalExercisesCompleted = totalExercisesCompleted + 1,
        totalScore = if (isCorrect) totalScore + exercise.difficulty.points else totalScore,
        exercisesByDifficulty = newExercisesByDifficulty,
        exercisesByCategory = newExercisesByCategory,
        dailyProgress = newDailyProgress
    )
}