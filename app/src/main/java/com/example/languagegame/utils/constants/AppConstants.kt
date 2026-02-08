package com.example.languagegame.utils.constants


object AppConstants {
    // Настройки приложения
    const val APP_NAME = "Language Master"
    const val APP_VERSION = "1.0.0"
    const val APP_BUILD = 1
    const val MIN_SDK_VERSION = 24
    const val TARGET_SDK_VERSION = 34

    // Ключи SharedPreferences
    const val PREFS_NAME = "language_game_prefs"
    const val KEY_USER_ID = "user_id"
    const val KEY_USER_NAME = "user_name"
    const val KEY_USER_EMAIL = "user_email"
    const val KEY_SELECTED_LANGUAGE = "selected_language"
    const val KEY_SOUND_ENABLED = "sound_enabled"
    const val KEY_VIBRATION_ENABLED = "vibration_enabled"
    const val KEY_NOTIFICATIONS_ENABLED = "notifications_enabled"
    const val KEY_FIRST_LAUNCH = "first_launch"
    const val KEY_LAST_SYNC = "last_sync"
    const val KEY_DAILY_STREAK = "daily_streak"
    const val KEY_LAST_PLAY_DATE = "last_play_date"

    // Настройки базы данных
    const val DATABASE_NAME = "language_game.db"
    const val DATABASE_VERSION = 1

    // Настройки API
    const val API_BASE_URL = "https://api.languagegame.com/"
    const val API_VERSION = "v1"
    const val API_KEY_HEADER = "X-API-Key"

    // Настройки аналитики
    const val ANALYTICS_ENABLED = true
    const val CRASH_REPORTING_ENABLED = true

    // Настройки монетизации
    const val ADS_ENABLED = false
    const val PREMIUM_PRICE = 299 // в рублях
    const val COINS_PER_EXERCISE = 10
    const val HINT_PRICE = 50 // монет

    // Настройки социальных функций
    const val MIN_USERNAME_LENGTH = 3
    const val MAX_USERNAME_LENGTH = 20
    const val MIN_PASSWORD_LENGTH = 6

    // Пути к ресурсам
    const val ASSETS_EXERCISES_PATH = "exercises/"
    const val ASSETS_LANGUAGES_PATH = "languages/"

    // Константы времени
    const val SPLASH_DELAY = 2000L // миллисекунды
    const val ANIMATION_DURATION = 300L
    const val TOAST_DURATION = 3000L
    const val DEBOUNCE_DELAY = 500L

    // Константы оформления
    const val CORNER_RADIUS = 12f
    const val ELEVATION = 4f
    const val PADDING_SMALL = 8
    const val PADDING_MEDIUM = 16
    const val PADDING_LARGE = 24

    // Константы производительности
    const val MAX_LOG_SIZE = 1024 * 1024 // 1 MB
    const val MAX_CACHE_SIZE = 50 * 1024 * 1024 // 50 MB
}