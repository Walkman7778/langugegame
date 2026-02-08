package com.example.languagegame.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.languagegame.domain.model.User
import com.example.languagegame.domain.model.UserStats
import com.example.languagegame.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    private val _stats = MutableStateFlow<List<UserStats>>(emptyList())
    val stats: StateFlow<List<UserStats>> = _stats.asStateFlow()

    val profileState = combine(_user, _stats) { user, stats ->
        ProfileState(user, stats)
    }

    init {
        loadUserData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            val currentUser = userRepository.getCurrentUser()
            _user.value = currentUser

            currentUser?.let { user ->
                userRepository.getUserStatsByUserId(user.id).collect { statsList ->
                    _stats.value = statsList
                }
            }
        }
    }

    fun updateUserProfile(name: String, selectedLanguage: String, avatarUrl: String?) {
        viewModelScope.launch {
            val currentUser = _user.value ?: return@launch
            val updatedUser = currentUser.copy(
                name = name,
                selectedLanguage = selectedLanguage,
                avatarUrl = avatarUrl
            )

            userRepository.updateUser(updatedUser)
            _user.value = updatedUser
        }
    }

    data class ProfileState(
        val user: User?,
        val stats: List<UserStats>
    ) {
        val totalScore: Int
            get() = stats.sumOf { it.totalScore }

        val totalExercises: Int
            get() = stats.sumOf { it.totalExercises }

        val languagesLearned: Int
            get() = stats.size

        val overallAccuracy: Double
            get() {
                val totalCorrect = stats.sumOf { it.correctAnswers }
                val totalExercises = stats.sumOf { it.totalExercises }
                return if (totalExercises > 0) {
                    (totalCorrect.toDouble() / totalExercises) * 100
                } else 0.0
            }
    }
}