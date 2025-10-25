package com.example.weatherapp.data.dto.mapper

import com.example.weatherapp.data.dto.weather.CurrentWeatherDTO
import com.example.weatherapp.data.dto.weather.CurrentWeatherUnitsDTO
import com.example.weatherapp.domain.model.CurrentWeather

fun CurrentWeatherDTO.toCurrentWeather(unitsDTO: CurrentWeatherUnitsDTO): CurrentWeather {
    return CurrentWeather(
        temperature = "${this.temperature}${unitsDTO.temperature}",
        weatherState = weatherCodeMapper(weatherCode),
        humidity = "${this.relativeHumidity}${unitsDTO.relativeHumidity}",
        windSpeed = "${this.windSpeed}${unitsDTO.windSpeed}",
        rain = "${this.rain}${unitsDTO.rain}",
        uvIndex = "${this.uvIndex}${unitsDTO.uvIndex}",
        pressure = "${this.pressure}${unitsDTO.pressure}",
        feelsLike = "${this.apparentTemperature}${unitsDTO.apparentTemperature}",
        isDay = this.isDay == 1
    )
}