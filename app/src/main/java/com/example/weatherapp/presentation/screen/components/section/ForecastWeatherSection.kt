package com.youssefmsaber.weatherapplication.presentation.composable.section

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.presentation.model.DailyWeatherUiState
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.Urbanist
import com.example.weatherapp.presentation.theme.White
import com.youssefmsaber.weatherapplication.presentation.composable.card.ForecastWeatherCard


@Composable
fun ForecastWeatherSection(
    modifier: Modifier = Modifier,
    color: Color,
    dailyWeather: List<DailyWeatherUiState>,
    isDay: Boolean
) {
    Column(modifier) {

        Text(
            "Next 7 days",
            style = TextStyle(
                color = color.copy(0.87f),
                fontFamily = Urbanist,
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
                letterSpacing = 0.25.sp
            ),
            modifier = Modifier
                .align(Alignment.Start)
                .padding(horizontal = 12.dp)
                .padding(bottom = 12.dp)
        )
        ForecastWeatherCard(
            modifier = Modifier
                .padding(horizontal = 12.dp)
                .padding(bottom = 32.dp),
            forecastWeather = dailyWeather.subList(
                1,
                dailyWeather.lastIndex
            ),
            isDay = isDay
        )
    }
}

@Preview("Day Preview")
@Composable
private fun ForecastWeatherSectionDayPreview() {
    ForecastWeatherSection(
        color = DarkBlue,
        dailyWeather = listOf(
            DailyWeatherUiState(
                dayName = "Monday",
            ),DailyWeatherUiState(
                dayName = "Monday",
            ),DailyWeatherUiState(
                dayName = "Monday",
            ),DailyWeatherUiState(
                dayName = "Monday",
            ),DailyWeatherUiState(
                dayName = "Monday",
            ),
        ),
        isDay = true
    )
}


@Preview(name = "Night Preview")
@Composable
private fun ForecastWeatherSectionNightPreview() {
    ForecastWeatherSection(
        color = White,
        dailyWeather = listOf(
            DailyWeatherUiState(
                dayName = "Monday",
            ),DailyWeatherUiState(
                dayName = "Monday",
            ),DailyWeatherUiState(
                dayName = "Monday",
            ),DailyWeatherUiState(
                dayName = "Monday",
            ),DailyWeatherUiState(
                dayName = "Monday",
            ),
        ),
        isDay = false
    )
}