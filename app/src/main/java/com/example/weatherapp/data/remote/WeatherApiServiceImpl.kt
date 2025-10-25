package com.example.weatherapp.data.remote

import com.example.weatherapp.data.dto.weather.WeatherDTO
import com.example.weatherapp.data.util.API_OPEN_METEO_URL
import com.example.weatherapp.data.util.CURRENT_PARAMS
import com.example.weatherapp.data.util.DAILY_PARAMS
import com.example.weatherapp.data.util.HOURLY_PARAMS
import com.example.weatherapp.data.util.TimeFormatter
import com.example.weatherapp.domain.model.Location
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse

class WeatherApiServiceImpl(
    private val client: HttpClient,
) : WeatherApiService {
    override suspend fun getWeather(location: Location): WeatherDTO {
        val (startDate, endDate) = TimeFormatter.dateFormatter()

        val response: HttpResponse = client.get(
            API_OPEN_METEO_URL +
                    "?latitude=${location.latitude}&longitude=${location.longitude}"
                    + "&current=${CURRENT_PARAMS}"
                    + "&hourly=${HOURLY_PARAMS}"
                    + "&daily=${DAILY_PARAMS}"
                    + "&start_date=$startDate&end_date=$endDate"
                    + "&timezone=auto"
        )
        return response.body()
    }
}