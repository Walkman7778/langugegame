package com.example.languagegame.utils.preferences


import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class AppPreferences(private val context: Context) {

    companion object {
        private val KEY_USER_ID = stringPreferencesKey("user_id")
        private val KEY_USER_NAME = stringPreferencesKey("user_name")
        private val KEY_USER_EMAIL = stringPreferencesKey("user_email")
        private val KEY_SELECTED_LANGUAGE = stringPreferencesKey("selected_language")
        private val KEY_SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        private val KEY_VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
        private val KEY_NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        private val KEY_FIRST_LAUNCH = booleanPreferencesKey("first_launch")
        private val KEY_LAST_SYNC = longPreferencesKey("last_sync")
        private val KEY_DAILY_STREAK = intPreferencesKey("daily_streak")
        private val KEY_LAST_PLAY_DATE = stringPreferencesKey("last_play_date")
        private val KEY_DIFFICULTY = stringPreferencesKey("difficulty")
        private val KEY_HIDE_PERCENTAGE = intPreferencesKey("hide_percentage")
        private val KEY_TIME_LIMIT = intPreferencesKey("time_limit")
        private val KEY_ENABLE_HINTS = booleanPreferencesKey("enable_hints")
        private val KEY_MAX_HINTS = intPreferencesKey("max_hints")
        private val KEY_ENABLE_TIMER = booleanPreferencesKey("enable_timer")
        private val KEY_SELECTED_CATEGORIES = stringSetPreferencesKey("selected_categories")
    }

    // User preferences
    suspend fun setCurrentUserId(userId: String) {
        context.dataStore.edit { preferences ->
            preferences[KEY_USER_ID] = userId
        }
    }

    val currentUserId: Flow<String?> = context.dataStore.data
        .map { preferences -> preferences[KEY_USER_ID] }

    suspend fun getCurrentUserId(): String? {
        return context.dataStore.data.map { it[KEY_USER_ID] }.first()
    }

    suspend fun setUserName(name: String) {
        context.dataStore.edit { preferences ->
            preferences[KEY_USER_NAME] = name
        }
    }

    val userName: Flow<String?> = context.dataStore.data
        .map { preferences -> preferences[KEY_USER_NAME] }

    suspend fun setUserEmail(email: String) {
        context.dataStore.edit { preferences ->
            preferences[KEY_USER_EMAIL] = email
        }
    }

    val userEmail: Flow<String?> = context.dataStore.data
        .map { preferences -> preferences[KEY_USER_EMAIL] }

    // Game settings
    suspend fun setSelectedLanguage(language: String) {
        context.dataStore.edit { preferences ->
            preferences[KEY_SELECTED_LANGUAGE] = language
        }
    }

    val selectedLanguage: Flow<String> = context.dataStore.data
        .map { preferences -> preferences[KEY_SELECTED_LANGUAGE] ?: "en" }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[KEY_SOUND_ENABLED] = enabled
        }
    }

    val soundEnabled: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[KEY_SOUND_ENABLED] ?: true }

    suspend fun setVibrationEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[KEY_VIBRATION_ENABLED] = enabled
        }
    }

    val vibrationEnabled: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[KEY_VIBRATION_ENABLED] ?: true }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[KEY_NOTIFICATIONS_ENABLED] = enabled
        }
    }

    val notificationsEnabled: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[KEY_NOTIFICATIONS_ENABLED] ?: true }

    // Game preferences
    suspend fun setDifficulty(difficulty: String) {
        context.dataStore.edit { preferences ->
            preferences[KEY_DIFFICULTY] = difficulty
        }
    }

    val difficulty: Flow<String> = context.dataStore.data
        .map { preferences -> preferences[KEY_DIFFICULTY] ?: "MEDIUM" }

    suspend fun setHidePercentage(percentage: Int) {
        context.dataStore.edit { preferences ->
            preferences[KEY_HIDE_PERCENTAGE] = percentage
        }
    }

    val hidePercentage: Flow<Int> = context.dataStore.data
        .map { preferences -> preferences[KEY_HIDE_PERCENTAGE] ?: 30 }

    suspend fun setTimeLimit(limit: Int) {
        context.dataStore.edit { preferences ->
            preferences[KEY_TIME_LIMIT] = limit
        }
    }

    val timeLimit: Flow<Int> = context.dataStore.data
        .map { preferences -> preferences[KEY_TIME_LIMIT] ?: 60 }

    suspend fun setEnableHints(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[KEY_ENABLE_HINTS] = enabled
        }
    }

    val enableHints: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[KEY_ENABLE_HINTS] ?: true }

    suspend fun setMaxHints(max: Int) {
        context.dataStore.edit { preferences ->
            preferences[KEY_MAX_HINTS] = max
        }
    }

    val maxHints: Flow<Int> = context.dataStore.data
        .map { preferences -> preferences[KEY_MAX_HINTS] ?: 3 }

    suspend fun setEnableTimer(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[KEY_ENABLE_TIMER] = enabled
        }
    }

    val enableTimer: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[KEY_ENABLE_TIMER] ?: true }

    suspend fun setSelectedCategories(categories: Set<String>) {
        context.dataStore.edit { preferences ->
            preferences[KEY_SELECTED_CATEGORIES] = categories
        }
    }

    val selectedCategories: Flow<Set<String>> = context.dataStore.data
        .map { preferences -> preferences[KEY_SELECTED_CATEGORIES] ?: emptySet() }

    // App state
    suspend fun setFirstLaunch(isFirstLaunch: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[KEY_FIRST_LAUNCH] = isFirstLaunch
        }
    }

    val isFirstLaunch: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[KEY_FIRST_LAUNCH] ?: true }

    suspend fun setLastSync(timestamp: Long) {
        context.dataStore.edit { preferences ->
            preferences[KEY_LAST_SYNC] = timestamp
        }
    }

    val lastSync: Flow<Long> = context.dataStore.data
        .map { preferences -> preferences[KEY_LAST_SYNC] ?: 0L }

    suspend fun setDailyStreak(streak: Int) {
        context.dataStore.edit { preferences ->
            preferences[KEY_DAILY_STREAK] = streak
        }
    }

    val dailyStreak: Flow<Int> = context.dataStore.data
        .map { preferences -> preferences[KEY_DAILY_STREAK] ?: 0 }

    suspend fun setLastPlayDate(date: String) {
        context.dataStore.edit { preferences ->
            preferences[KEY_LAST_PLAY_DATE] = date
        }
    }

    val lastPlayDate: Flow<String?> = context.dataStore.data
        .map { preferences -> preferences[KEY_LAST_PLAY_DATE] }

    // Clear all preferences
    suspend fun clear() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }

    suspend fun clearUserData() {
        context.dataStore.edit { preferences ->
            preferences.remove(KEY_USER_ID)
            preferences.remove(KEY_USER_NAME)
            preferences.remove(KEY_USER_EMAIL)
            preferences.remove(KEY_DAILY_STREAK)
            preferences.remove(KEY_LAST_PLAY_DATE)
        }
    }
}