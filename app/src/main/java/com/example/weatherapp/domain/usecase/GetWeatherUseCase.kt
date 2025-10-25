package com.example.weatherapp.domain.usecase

import com.example.weatherapp.domain.GoogleLocationService
import com.example.weatherapp.domain.model.Weather
import com.example.weatherapp.domain.repository.WeatherRepository

class GetWeatherUseCase(
    private val googleLocationService: GoogleLocationService,
    private val weatherRepository: WeatherRepository
) {

    suspend operator fun invoke(): Weather {
        val location = googleLocationService.getCurrentLocation()
        val weather = weatherRepository.getWeatherData(location)
        return weather
    }
}
