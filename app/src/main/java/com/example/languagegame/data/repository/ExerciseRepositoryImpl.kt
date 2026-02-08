package com.example.languagegame.data.repository


import com.example.languagegame.data.local.dao.ExerciseDao
import com.example.languagegame.data.model.toData
import com.example.languagegame.data.model.toDomain // для data.model.Exercise -> DomainExercise
import com.example.languagegame.data.model.toEntity
import com.example.languagegame.data.remote.api.LanguageApi
import com.example.languagegame.data.remote.dto.ExerciseDto
import com.example.languagegame.data.remote.dto.toEntity
import com.example.languagegame.domain.model.DifficultyLevel
import com.example.languagegame.domain.model.Exercise
import com.example.languagegame.domain.repository.ExerciseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class ExerciseRepositoryImpl @Inject constructor(
    private val exerciseDao: ExerciseDao,
    private val languageApi: LanguageApi
) : ExerciseRepository {

    override fun getExercisesByLanguageAndDifficulty(
        language: String,
        difficulty: DifficultyLevel
    ): Flow<List<Exercise>> {
        return exerciseDao.getExercisesByLanguageAndDifficulty(language, difficulty.name)
            .map { entities ->
                entities.map { entity ->
                    // Entity -> Data -> Domain
                    entity.toData().toDomain()
                }
            }
    }

    override suspend fun getRandomExercise(
        language: String,
        difficulty: DifficultyLevel
    ): Exercise? {
        return exerciseDao.getRandomExercise(language, difficulty.name)
            ?.toData() // Entity -> Data
            ?.toDomain() // Data -> Domain
    }

    override suspend fun fetchExercisesFromRemote(
        language: String,
        difficulty: DifficultyLevel?,
        category: String?
    ): List<Exercise> {
        val response = languageApi.getExercises(
            language = language,
            difficulty = difficulty?.name?.lowercase(),
            category = category
        )

        return if (response.isSuccessful) {
            response.body()?.map { dto: ExerciseDto ->
                // DTO -> Data -> Domain (через Data модель)
                dto.toEntity().toDomain()
            } ?: emptyList()
        } else {
            emptyList()
        }
    }

    override suspend fun insertExercises(exercises: List<Exercise>) {
        // Domain -> Data -> Entity
        val entities = exercises.map { domainExercise: Exercise ->
            domainExercise.toData().toEntity()
        }
        exerciseDao.insertExercises(entities)
    }

    override suspend fun getExerciseById(id: String): Exercise? {
        return exerciseDao.getExerciseById(id)
            ?.toData() // Entity -> Data
            ?.toDomain() // Data -> Domain
    }

    override suspend fun getExerciseCountByLanguage(language: String): Int {
        return exerciseDao.getExerciseCountByLanguage(language)
    }

    override suspend fun getCategoriesByLanguage(language: String): List<String> {
        val response = languageApi.getCategories(language)
        return if (response.isSuccessful) {
            response.body() ?: emptyList()
        } else {
            emptyList()
        }
    }
}