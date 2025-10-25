package com.example.weatherapp.presentation.model

import com.example.weatherapp.domain.model.Weather

data class WeatherUiState(
    val currentWeather: CurrentWeatherUiState  = CurrentWeatherUiState(),
    val dailyWeather: List<DailyWeatherUiState> = emptyList(),
    val hourlyWeather: List<HourlyWeatherUiState> = emptyList(),
    val government: String = ""
)

fun Weather.toWeatherUiState(): WeatherUiState {
    val isDay = currentWeather.isDay
    return WeatherUiState(
        currentWeather = currentWeather.toCurrentWeatherUiState(),
        dailyWeather = dailyWeather.map { it.toDailyWeatherUiState(isDay) },
        hourlyWeather = hourlyWeather.map { it.toHourlyWeatherUiState(currentWeather.isDay) },
        government = government
    )
}