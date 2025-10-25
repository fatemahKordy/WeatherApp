package com.example.weatherapp.domain.model

import com.example.weatherapp.domain.model.enums.WeatherState

data class HourlyWeather(
    val time: String,
    val temperature: String,
    val weatherState: WeatherState,
    val isDay: Boolean
)