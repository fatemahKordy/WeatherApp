package com.example.weatherapp.data.dto.weather



import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HourlyWeatherUnitsDTO(
    @SerialName("temperature_2m")
    val temperature: String,
    @SerialName("time")
    val time: String,
    @SerialName("weather_code")
    val weatherCode: String,
    @SerialName("is_day")
    val isDay: String
)
