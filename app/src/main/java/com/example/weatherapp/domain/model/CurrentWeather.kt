package com.example.weatherapp.domain.model

import com.example.weatherapp.domain.model.enums.WeatherState

data class CurrentWeather(
    val temperature: String,
    val weatherState: WeatherState,
    val humidity: String,
    val windSpeed: String,
    val rain: String,
    val uvIndex: String,
    val pressure: String,
    val feelsLike: String,
    val isDay: Boolean
)
