package com.example.languagegame.domain.usecase


import com.example.languagegame.domain.model.DifficultyLevel
import com.example.languagegame.domain.model.Exercise
import com.example.languagegame.domain.repository.ExerciseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetExercisesUseCase @Inject constructor(
    private val repository: ExerciseRepository
) {
    operator fun invoke(
        language: String,
        difficulty: DifficultyLevel
    ): Flow<List<Exercise>> {
        return repository.getExercisesByLanguageAndDifficulty(language, difficulty)
    }
}