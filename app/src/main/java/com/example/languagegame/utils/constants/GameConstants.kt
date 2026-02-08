package com.example.languagegame.utils.constants


object GameConstants {
    // Настройки игры
    const val DEFAULT_TIME_LIMIT = 60 // секунд
    const val DEFAULT_HINTS_COUNT = 3
    const val DEFAULT_EXERCISES_PER_GAME = 10
    const val MAX_HINTS_PER_EXERCISE = 3
    const val MIN_WORD_LENGTH_FOR_HINT = 4

    // Баллы и награды
    const val BASE_SCORE_PER_WORD = 10
    const val TIME_BONUS_MULTIPLIER = 2
    const val PERFECT_SCORE_BONUS = 50
    const val STREAK_BONUS = 5
    const val HINT_PENALTY = 5

    // Уровни сложности
    const val EASY_HIDE_PERCENTAGE = 30
    const val MEDIUM_HIDE_PERCENTAGE = 50
    const val HARD_HIDE_PERCENTAGE = 70

    const val EASY_TIME_MULTIPLIER = 1.5f
    const val MEDIUM_TIME_MULTIPLIER = 1.0f
    const val HARD_TIME_MULTIPLIER = 0.7f

    // Опыт и уровни
    const val BASE_EXP_PER_EXERCISE = 10
    const val EXP_MULTIPLIER_PER_LEVEL = 100
    const val MAX_LEVEL = 100

    // Настройки точности
    const val MIN_SIMILARITY_FOR_CORRECT = 0.8
    const val PARTIAL_CREDIT_THRESHOLD = 0.6

    // Категории упражнений
    val EXERCISE_CATEGORIES = listOf(
        "Общие фразы",
        "Путешествия",
        "Еда и рестораны",
        "Бизнес",
        "Наука и технологии",
        "Искусство и культура",
        "Спорт",
        "Здоровье",
        "Образование",
        "Развлечения"
    )

    // Поддерживаемые языки
    val SUPPORTED_LANGUAGES = mapOf(
        "en" to "Английский",
        "es" to "Испанский",
        "fr" to "Французский",
        "de" to "Немецкий",
        "ru" to "Русский",
        "zh" to "Китайский",
        "ja" to "Японский",
        "ko" to "Корейский",
        "it" to "Итальянский",
        "pt" to "Португальский",
        "ar" to "Арабский",
        "hi" to "Хинди",
        "tr" to "Турецкий",
        "nl" to "Нидерландский",
        "pl" to "Польский"
    )

    // Настройки кэширования
    const val CACHE_DURATION = 24 * 60 * 60 * 1000L // 24 часа
    const val MAX_CACHED_EXERCISES = 100

    // Настройки сети
    const val API_TIMEOUT = 30L // секунды
    const val RETRY_COUNT = 3
    const val RETRY_DELAY = 1000L // миллисекунды
}