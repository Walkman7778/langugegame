package com.example.languagegame.domain.repository


import kotlinx.coroutines.flow.Flow

/**
 * Репозиторий для работы с языками
 */
interface LanguageRepository {

    /**
     * Получить список доступных языков
     * @return Flow со списком языков
     */
    fun getAvailableLanguages(): Flow<List<Language>>

    /**
     * Получить язык по коду
     * @param code Код языка (например, "en", "ru")
     * @return Язык или null если не найден
     */
    suspend fun getLanguageByCode(code: String): Language?

    /**
     * Вставить языки в базу данных
     * @param languages Список языков для вставки
     */
    suspend fun insertLanguages(languages: List<Language>)

    /**
     * Обновить количество упражнений для языка
     * @param code Код языка
     * @param count Новое количество упражнений
     */
    suspend fun updateExerciseCount(code: String, count: Int)

    /**
     * Загрузить языки с удаленного сервера
     * @param api API для работы с языками
     * @return Список загруженных языков
     */
    suspend fun fetchLanguagesFromRemote(api: com.example.languagegame.data.remote.api.LanguageApi): List<Language>

    /**
     * Получить количество доступных языков
     * @return Количество языков
     */
    suspend fun getAvailableLanguagesCount(): Int
}