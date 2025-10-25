package com.example.weatherapp.data.dto.weather


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherDTO(
    @SerialName("current")
    val currentWeather: CurrentWeatherDTO,
    @SerialName("daily")
    val dailyWeather: DailyWeatherDTO,
    @SerialName("hourly")
    val hourlyWeather: HourlyWeatherDTO,
    @SerialName("latitude")
    val latitude: Double,
    @SerialName("longitude")
    val longitude: Double,
    @SerialName("timezone")
    val timezone: String,
    @SerialName("timezone_abbreviation")
    val timezoneAbbreviation: String,
    @SerialName("utc_offset_seconds")
    val utcOffsetSeconds: Int,
    @SerialName("hourly_units")
    val hourlyWeatherUnits: HourlyWeatherUnitsDTO,
    @SerialName("daily_units")
    val dailyWeatherUnits: DailyWeatherUnitsDTO,
    @SerialName("current_units")
    val currentWeatherUnits: CurrentWeatherUnitsDTO,
)