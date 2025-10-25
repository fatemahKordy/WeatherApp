package com.example.weatherapp.data.repository

import com.example.weatherapp.data.dto.mapper.toWeather
import com.example.weatherapp.data.remote.WeatherApiService
import com.example.weatherapp.domain.model.Location
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.repository.WeatherRepository

class WeatherRepositoryImpl(
    private val weatherApi: WeatherApiService,
) : WeatherRepository {
    override suspend fun getWeatherData(location: Location): Weather {
        val response = weatherApi.getWeather(location)
        return response.toWeather(location.government)
    }
}