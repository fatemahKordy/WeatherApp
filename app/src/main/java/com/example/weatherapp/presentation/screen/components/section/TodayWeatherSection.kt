package com.youssefmsaber.weatherapplication.presentation.composable.section

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import com.example.weatherapp.presentation.model.HourlyWeatherUiState
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.Urbanist
import com.example.weatherapp.presentation.theme.White
import com.youssefmsaber.weatherapplication.presentation.composable.card.HourlyWeatherCard


@Composable
fun TodayWeatherSection(
    modifier: Modifier = Modifier,
    color: Color,
    hourlyWeather: List<HourlyWeatherUiState>,
    isDay: Boolean = true
) {
    Column(
        modifier
    ) {

        Text(
            "Today",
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
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        ) {
            items(hourlyWeather) {
                HourlyWeatherCard(
                    weather = it,
                    isDay = isDay
                )
            }
        }
    }
}

@Preview(name = "Day Preview", showBackground = true, backgroundColor = 1230)
@Composable
private fun TodayWeatherSectionDayPreview() {
    TodayWeatherSection(
        color = DarkBlue,
        hourlyWeather = listOf(
            HourlyWeatherUiState(time = "12:00 AM", isDay = true),
            HourlyWeatherUiState(time = "12:00 AM", isDay = true),
            HourlyWeatherUiState(time = "12:00 AM", isDay = false),
            HourlyWeatherUiState(time = "12:00 AM", isDay = false),
        ),
        isDay = true
    )
}

@Preview(name = "Night Preview")
@Composable
private fun TodayWeatherSectionNightPreview() {
    TodayWeatherSection(
        color = White,
        hourlyWeather = listOf(
            HourlyWeatherUiState(time = "12:00 AM"),
            HourlyWeatherUiState(time = "12:00 AM"),
            HourlyWeatherUiState(time = "12:00 AM"),
            HourlyWeatherUiState(time = "12:00 AM"),
        ),
        isDay = false
    )
}