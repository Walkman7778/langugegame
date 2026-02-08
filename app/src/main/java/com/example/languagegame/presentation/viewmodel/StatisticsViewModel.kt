package com.example.languagegame.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.languagegame.domain.model.UserStats
import com.example.languagegame.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _stats = MutableStateFlow<List<UserStats>>(emptyList())
    val stats: StateFlow<List<UserStats>> = _stats.asStateFlow()

    private val _selectedLanguage = MutableStateFlow<String?>(null)
    val selectedLanguage: StateFlow<String?> = _selectedLanguage.asStateFlow()

    init {
        loadStatistics()
    }

    private fun loadStatistics() {
        viewModelScope.launch {
            val currentUser = userRepository.getCurrentUser()
            currentUser?.let { user ->
                userRepository.getUserStatsByUserId(user.id).collect { statsList ->
                    _stats.value = statsList
                    if (statsList.isNotEmpty() && _selectedLanguage.value == null) {
                        _selectedLanguage.value = statsList.first().language
                    }
                }
            }
        }
    }

    fun selectLanguage(language: String) {
        _selectedLanguage.value = language
    }

    fun getStatsForLanguage(language: String): UserStats? {
        return _stats.value.find { it.language == language }
    }

    fun getOverallStats(): StatisticsState {
        val statsList = _stats.value

        return StatisticsState(
            totalScore = statsList.sumOf { it.totalScore },
            totalExercises = statsList.sumOf { it.totalExercises },
            completedExercises = statsList.sumOf { it.completedExercises },
            correctAnswers = statsList.sumOf { it.correctAnswers },
            incorrectAnswers = statsList.sumOf { it.incorrectAnswers },
            languagesLearned = statsList.size,
            bestScore = statsList.maxOfOrNull { it.bestScore } ?: 0,
            averageAccuracy = if (statsList.isNotEmpty()) {
                statsList.sumOf { it.accuracy } / statsList.size
            } else 0.0,
            averageCompletionRate = if (statsList.isNotEmpty()) {
                statsList.sumOf { it.completionRate } / statsList.size
            } else 0.0
        )
    }

    data class StatisticsState(
        val totalScore: Int,
        val totalExercises: Int,
        val completedExercises: Int,
        val correctAnswers: Int,
        val incorrectAnswers: Int,
        val languagesLearned: Int,
        val bestScore: Int,
        val averageAccuracy: Double,
        val averageCompletionRate: Double
    ) {
        val overallAccuracy: Double
            get() = if (totalExercises > 0) {
                (correctAnswers.toDouble() / totalExercises) * 100
            } else 0.0

        val completionRate: Double
            get() = if (totalExercises > 0) {
                (completedExercises.toDouble() / totalExercises) * 100
            } else 0.0

        val averageTimePerExercise: Double
            get() = if (completedExercises > 0) {
                // Здесь можно добавить расчет среднего времени
                45.0 // Примерное значение
            } else 0.0
    }
}