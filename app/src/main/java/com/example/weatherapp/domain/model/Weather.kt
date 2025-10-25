package com.example.weatherapp.domain.model

data class Weather(
    val government: String,
    val currentWeather: CurrentWeather,
    val hourlyWeather: List<HourlyWeather>,
    val dailyWeather: List<DailyWeather>
)