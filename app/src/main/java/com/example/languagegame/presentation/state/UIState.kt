package com.example.languagegame.presentation.state


sealed class UIState {
    object Loading : UIState()
    object Guest : UIState()
    data class Success(val data: Any) : UIState()
    data class Error(val message: String) : UIState()
}