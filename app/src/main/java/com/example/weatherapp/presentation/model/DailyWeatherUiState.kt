package com.example.weatherapp.presentation.model

import com.example.weatherapp.R
import com.example.weatherapp.domain.model.DailyWeather
import com.example.weatherapp.presentation.util.getDayName

data class DailyWeatherUiState(
    val dayName: String = "Sunday",
    val minTemperature: String = "32.0 °C",
    val maxTemperature: String = "32.0 °C",
    val weatherImage: Int = R.drawable.clear_sky_day
)

fun DailyWeather.toDailyWeatherUiState(isDay: Boolean): DailyWeatherUiState {
    return DailyWeatherUiState(
        dayName = getDayName(date),
        minTemperature = minTemperature,
        maxTemperature = maxTemperature,
        weatherImage = weatherState.getIconResource(isDay)
    )
}