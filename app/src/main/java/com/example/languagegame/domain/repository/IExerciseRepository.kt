package com.example.languagegame.domain.repository


import com.example.languagegame.domain.model.DifficultyLevel
import com.example.languagegame.domain.model.Exercise
import kotlinx.coroutines.flow.Flow

interface ExerciseRepository {
    fun getExercisesByLanguageAndDifficulty(
        language: String,
        difficulty: DifficultyLevel
    ): Flow<List<Exercise>>

    suspend fun getRandomExercise(
        language: String,
        difficulty: DifficultyLevel
    ): Exercise?

    suspend fun fetchExercisesFromRemote(
        language: String,
        difficulty: DifficultyLevel? = null,
        category: String? = null
    ): List<Exercise>

    suspend fun insertExercises(exercises: List<Exercise>)

    suspend fun getExerciseById(id: String): Exercise?

    suspend fun getExerciseCountByLanguage(language: String): Int

    suspend fun getCategoriesByLanguage(language: String): List<String>
}