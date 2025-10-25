package com.example.weatherapp.data.remote

import com.example.weatherapp.data.dto.weather.WeatherDTO
import com.example.weatherapp.domain.model.Location


interface WeatherApiService {
    suspend fun getWeather(location: Location): WeatherDTO
}