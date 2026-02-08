package com.example.languagegame.data.repository


import com.example.languagegame.data.local.dao.LanguageDao
import com.example.languagegame.data.remote.api.LanguageApi
import com.example.languagegame.domain.repository.LanguageRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject




class LanguageRepositoryImpl @Inject constructor(
    private val languageDao: LanguageDao
) : LanguageRepository {

    override fun getAvailableLanguages(): Flow<List<Language>> {
        return languageDao.getAvailableLanguages()
            .map { entities ->
                entities.map { it.toDomain() }
            }
    }

    override suspend fun getLanguageByCode(code: String): Language? {
        return languageDao.getLanguageByCode(code)?.toDomain()
    }

    override suspend fun insertLanguages(languages: List<Language>) {
        val entities = languages.map { it.toEntity() }
        languageDao.insertLanguages(entities)
    }

    override suspend fun updateExerciseCount(code: String, count: Int) {
        languageDao.updateExerciseCount(code, count)
    }

    override suspend fun fetchLanguagesFromRemote(api: LanguageApi): List<Language> {
        val response = api.getAvailableLanguages()
        return if (response.isSuccessful) {
            response.body()?.map { it.toEntity().toDomain() } ?: emptyList()
        } else {
            emptyList()
        }
    }

    override suspend fun getAvailableLanguagesCount(): Int {
        return languageDao.getAvailableLanguagesCount()
    }
}