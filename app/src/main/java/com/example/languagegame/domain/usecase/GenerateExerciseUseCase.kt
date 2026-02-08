package com.example.languagegame.domain.usecase


import com.example.languagegame.domain.model.DifficultyLevel
import com.example.languagegame.domain.model.Exercise
import com.example.languagegame.domain.repository.ExerciseRepository
import com.example.languagegame.utils.helpers.ExerciseGenerator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GenerateExerciseUseCase @Inject constructor(
    private val repository: ExerciseRepository,
    private val generator: ExerciseGenerator
) {
    suspend operator fun invoke(
        language: String,
        difficulty: DifficultyLevel
    ): Exercise {
        return withContext(Dispatchers.IO) {
            // Пытаемся получить случайное упражнение из базы
            repository.getRandomExercise(language, difficulty)
                ?: generateNewExercise(language, difficulty)
        }
    }

    private suspend fun generateNewExercise(
        language: String,
        difficulty: DifficultyLevel
    ): Exercise {
        // Получаем тексты из базы или удаленного источника
        val exercises = repository.fetchExercisesFromRemote(language, difficulty)

        if (exercises.isNotEmpty()) {
            // Выбираем случайный текст и генерируем упражнение
            val randomExercise = exercises.random()
            return generator.generateExercise(
                language = language,
                difficulty = difficulty,
                text = randomExercise.originalText
            )
        }

        // Если нет упражнений, генерируем тестовое
        return generator.generateTestExercise(language, difficulty)
    }
}