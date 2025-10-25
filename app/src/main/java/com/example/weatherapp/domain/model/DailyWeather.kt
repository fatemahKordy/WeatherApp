package com.example.weatherapp.domain.model

import com.example.weatherapp.domain.model.enums.WeatherState

data class DailyWeather(
    val date: String,
    val weatherState: WeatherState,
    val maxTemperature: String,
    val minTemperature: String,
)
