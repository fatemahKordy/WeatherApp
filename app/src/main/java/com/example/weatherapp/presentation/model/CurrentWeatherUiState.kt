package com.example.weatherapp.presentation.model

import com.example.weatherapp.R
import com.example.weatherapp.domain.model.CurrentWeather

data class CurrentWeatherUiState(
    val temperature: String = "",
    val currentWeatherName: Int = R.string.weather_clear_sky,
    val currentWeatherImage: Int = R.drawable.clear_sky_day,
    val details: List<WeatherDetailUiModel> = emptyList(),
    val isDay: Boolean = false
)

fun CurrentWeather.toCurrentWeatherUiState(): CurrentWeatherUiState {
    return CurrentWeatherUiState(
        temperature = temperature,
        currentWeatherName = weatherState.stringResource,
        currentWeatherImage = weatherState.getIconResource(isDay),
        details = listOf(
            WeatherDetailUiModel(
                title = "Wind",
                value = windSpeed,
                icon = R.drawable.fast_wind_icon
            ),
            WeatherDetailUiModel(
                title = "Humidity",
                value = humidity,
                icon = R.drawable.humidity_icon
            ),
            WeatherDetailUiModel(
                title = "Rain",
                value = rain,
                icon = R.drawable.rain_icon
            ),
            WeatherDetailUiModel(
                title = "UV Index",
                value = uvIndex,
                icon = R.drawable.uv_icon
            ),
            WeatherDetailUiModel(
                title = "Pressure",
                value = pressure,
                icon = R.drawable.arrow_down_icon
            ),
            WeatherDetailUiModel(
                title = "Feels like",
                value = feelsLike,
                icon = R.drawable.temperature_icon
            ),
        ),
        isDay = isDay,
    )
}