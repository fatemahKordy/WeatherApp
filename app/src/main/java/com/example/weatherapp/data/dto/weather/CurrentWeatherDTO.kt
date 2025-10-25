package com.example.weatherapp.data.dto.weather

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CurrentWeatherDTO(
    @SerialName("apparent_temperature")
    val apparentTemperature: Double,
    @SerialName("precipitation_probability")
    val rain: Double,
    @SerialName("pressure_msl")
    val pressure: Double,
    @SerialName("relative_humidity_2m")
    val relativeHumidity: Int,
    @SerialName("temperature_2m")
    val temperature: Double,
    @SerialName("time")
    val time: String,
    @SerialName("uv_index")
    val uvIndex: Double,
    @SerialName("weather_code")
    val weatherCode: Int,
    @SerialName("wind_speed_10m")
    val windSpeed: Double,
    @SerialName("is_day")
    val isDay: Int
)
