package com.example.weatherapp.data.dto.mapper

import com.example.weatherapp.data.dto.weather.WeatherDTO
import com.example.weatherapp.domain.model.Weather

fun WeatherDTO.toWeather(government: String): Weather {
    return Weather(
        currentWeather = currentWeather.toCurrentWeather(currentWeatherUnits),
        hourlyWeather = hourlyWeather.toHourlyWeather(
            hourlyWeatherUnits,
            hourlyWeather.filterRemainingTodayHours()
        ),
        dailyWeather = dailyWeather.toDailyWeather(dailyWeatherUnits),
        government = government
    )
}