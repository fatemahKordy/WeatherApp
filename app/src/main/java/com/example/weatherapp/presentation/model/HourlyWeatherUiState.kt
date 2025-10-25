package com.example.weatherapp.presentation.model

import com.example.weatherapp.R
import com.example.weatherapp.domain.model.HourlyWeather

data class HourlyWeatherUiState(
    val time: String = "",
    val temperature: String = "32.0 °C",
    val weatherImage: Int = R.drawable.thunderstrom_with_slight_hail_night,
    val isDay: Boolean = false
)

fun HourlyWeather.toHourlyWeatherUiState(isDay: Boolean): HourlyWeatherUiState {
    return HourlyWeatherUiState(
        time = time,
        temperature = temperature,
        weatherImage = weatherState.getIconResource(isDay),
        isDay = isDay
    )
}