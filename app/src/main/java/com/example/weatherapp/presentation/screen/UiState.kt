package com.example.weatherapp.presentation.screen

import com.example.weatherapp.domain.model.Weather

sealed class UiState {
    object Loading : UiState()
    data class Success(val data: Weather) : UiState()
    data class Error(val message: String) : UiState()
}
