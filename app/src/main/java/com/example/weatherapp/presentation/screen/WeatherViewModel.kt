package com.example.weatherapp.presentation.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.usecase.GetWeatherUseCase
import kotlinx.coroutines.flow.MutableStateFlow

import kotlinx.coroutines.launch

class WeatherViewModel(
    private val getWeatherUseCase: GetWeatherUseCase
) : ViewModel() {

    var weatherData = MutableStateFlow<UiState>(UiState.Loading)
        private set

    init {
        getWeather()
    }

    fun getWeather() {
        viewModelScope.launch {
            weatherData.value = UiState.Loading

            runCatching {
                getWeatherUseCase()
            }.onSuccess { weather ->
                weatherData.value = UiState.Success(weather)
            }.onFailure { e ->
                weatherData.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
