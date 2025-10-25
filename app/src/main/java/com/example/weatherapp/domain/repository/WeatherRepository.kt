package com.example.weatherapp.domain.repository

import com.example.weatherapp.domain.model.Location
import com.example.weatherapp.domain.model.Weather

interface WeatherRepository {
    suspend fun getWeatherData(location: Location): Weather
}