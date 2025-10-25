package com.youssefmsaber.weatherapplication.presentation.composable.card

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.weatherapp.R
import com.example.weatherapp.presentation.model.DailyWeatherUiState
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.White


@Composable
fun ForecastWeatherCard(
    forecastWeather: List<DailyWeatherUiState>,
    modifier: Modifier = Modifier,
    isDay: Boolean = false
) {
    val backgroundColor = if (isDay) White else DarkBlue
    val borderColor = if (!isDay) White else DarkBlue

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(backgroundColor.copy(0.7f), shape = RoundedCornerShape(24.dp))
            .border(1.dp, color = borderColor.copy(0.08f), shape = RoundedCornerShape(24.dp))
    ) {
        Column {
            forecastWeather.forEachIndexed { index, dayWeather ->
                DayWeatherCard(
                    dailyWeather = dayWeather,
                    isDay = isDay
                )
                if (index < forecastWeather.lastIndex) {
                    HorizontalDivider(
                        color = borderColor.copy(0.08f),
                        thickness = 1.dp
                    )
                }
            }
        }
    }
}

@Preview("Day Preview")
@Composable
private fun ForecastWeatherCardDayPreview() {
    ForecastWeatherCard(
        listOf(
            DailyWeatherUiState(),
            DailyWeatherUiState(
                dayName = "Sunday",
                minTemperature = "32.0 °C",
                maxTemperature = "34.0 °C",
            ),
            DailyWeatherUiState(
                dayName = "Monday",
                minTemperature = "32.0 °C",
                maxTemperature = "34.0 °C",
            ),
            DailyWeatherUiState(
                dayName = "Thursday"
            ),
            DailyWeatherUiState(
                dayName = "Friday",
            ),
            DailyWeatherUiState(
                dayName = "Saturday",
            ),
            DailyWeatherUiState(
                dayName = "wendsday"
            ),
        ),
        isDay = true
    )
}

@Preview("Night Preview")
@Composable
private fun ForecastWeatherCardNightPreview() {
    ForecastWeatherCard(
        listOf(
            DailyWeatherUiState(
                weatherImage = R.drawable.clear_sky_night
            ),
            DailyWeatherUiState(
                dayName = "Sunday",
                minTemperature = "32.0 °C",
                maxTemperature = "34.0 °C",
                weatherImage = R.drawable.clear_sky_night
            ),
            DailyWeatherUiState(
                dayName = "Monday",
                minTemperature = "32.0 °C",
                maxTemperature = "34.0 °C",
                weatherImage = R.drawable.clear_sky_night
            ),
            DailyWeatherUiState(
                dayName = "Thursday",
                weatherImage = R.drawable.clear_sky_night
            ),
            DailyWeatherUiState(
                dayName = "Friday",
                weatherImage = R.drawable.clear_sky_night
            ),
            DailyWeatherUiState(
                dayName = "Saturday",
                weatherImage = R.drawable.clear_sky_night
            ),
            DailyWeatherUiState(
                dayName = "wendsday",
                weatherImage = R.drawable.clear_sky_night
            ),
        )
    )
}