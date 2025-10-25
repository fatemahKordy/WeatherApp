package com.example.weatherapp.data.dto.mapper

import com.example.weatherapp.data.dto.weather.DailyWeatherDTO
import com.example.weatherapp.data.dto.weather.DailyWeatherUnitsDTO
import com.example.weatherapp.domain.model.DailyWeather

fun DailyWeatherDTO.toDailyWeather(dailyUnits: DailyWeatherUnitsDTO): List<DailyWeather> {
    return this.date.mapIndexed { index, dateValue ->
        DailyWeather(
            date = dateValue,
            weatherState = weatherCodeMapper(this.weatherCode[index]),
            maxTemperature = "${this.maxTemperature[index]}${dailyUnits.maxTemperature}",
            minTemperature = "${this.minTemperature[index]}${dailyUnits.minTemperature}"
        )
    }
}