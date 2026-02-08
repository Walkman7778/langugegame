package com.example.languagegame.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.languagegame.domain.model.User
import com.example.languagegame.domain.repository.UserRepository
import com.example.languagegame.presentation.state.UIState
import com.example.languagegame.utils.preferences.AppPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val preferences: AppPreferences
) : ViewModel() {

    private val _uiState = MutableStateFlow<UIState>(UIState.Loading)
    val uiState: StateFlow<UIState> = _uiState.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    init {
        checkUserSession()
    }

    private fun checkUserSession() {
        viewModelScope.launch {
            _uiState.value = UIState.Loading
            try {
                val user = userRepository.getCurrentUser()
                if (user != null) {
                    _currentUser.value = user
                    _uiState.value = UIState.Success(user)
                } else {
                    _uiState.value = UIState.Guest
                }
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun loginUser(user: User) {
        viewModelScope.launch {
            try {
                userRepository.createUser(user)
                _currentUser.value = user
                _uiState.value = UIState.Success(user)
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Login failed")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            try {
                userRepository.logout()
                _currentUser.value = null
                _uiState.value = UIState.Guest
            } catch (e: Exception) {
                _uiState.value = UIState.Error(e.message ?: "Logout failed")
            }
        }
    }

    fun updateUser(user: User) {
        viewModelScope.launch {
            try {
                userRepository.updateUser(user)
                _currentUser.value = user
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}