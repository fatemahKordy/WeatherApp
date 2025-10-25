package com.example.weatherapp.data.dto.mapper

import com.example.weatherapp.data.dto.weather.HourlyWeatherDTO
import com.example.weatherapp.data.dto.weather.HourlyWeatherUnitsDTO
import com.example.weatherapp.data.util.TimeFormatter
import com.example.weatherapp.domain.model.HourlyWeather
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime

fun HourlyWeatherDTO.toHourlyWeather(
    unitsDTO: HourlyWeatherUnitsDTO,
    hours: List<Int>
): List<HourlyWeather> {
    return hours.map { index ->
        HourlyWeather(
            time = TimeFormatter.hourFormatter(time[index]),
            temperature = "${temperature[index]} ${unitsDTO.temperature}",
            weatherState = weatherCodeMapper(weatherCode[index]),
            isDay = isDay[index] == 1
        )
    }
}

fun HourlyWeatherDTO.filterRemainingTodayHours(): List<Int> {
    // Input format: yyyy-MM-dd'T'HH:mm
    val inputFormatter = LocalDateTime.Format {
        year(); char('-'); monthNumber(); char('-'); dayOfMonth()
        char('T')
        hour(); char(':'); minute()
    }

    val now = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
    val today = now.date

    return time.indices.filter { i ->
        val dateTime = runCatching { LocalDateTime.parse(time[i], inputFormatter) }.getOrNull()
        dateTime != null && dateTime.date == today && dateTime > now
    }
}