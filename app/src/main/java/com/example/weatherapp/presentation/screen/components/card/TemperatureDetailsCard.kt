package com.youssefmsaber.weatherapplication.presentation.composable.card


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.R
import com.example.weatherapp.presentation.model.CurrentWeatherUiState
import com.example.weatherapp.presentation.model.DailyWeatherUiState
import com.example.weatherapp.presentation.screen.components.text.MinMaxTemperature
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.Urbanist
import com.example.weatherapp.presentation.theme.White


@Composable
fun TemperatureDetailsCard(
    modifier: Modifier = Modifier,
    currentWeather: CurrentWeatherUiState,
    todayWeather: DailyWeatherUiState,
    color: Color,
) {
    val backgroundColor = if (currentWeather.isDay) DarkBlue else White
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = currentWeather.temperature,
            style = TextStyle(
                color = color,
                fontFamily = Urbanist,
                fontSize = 64.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.25.sp
            ),
            modifier = Modifier
        )
        Text(
            text =  stringResource(id = currentWeather.currentWeatherName),
            style = TextStyle(
                color = color,
                fontFamily = Urbanist,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.25.sp
            ),
            modifier = Modifier
                .padding(bottom = 12.dp)
        )
        Box(
            Modifier
                .height(35.dp)
                .background(backgroundColor.copy(0.08f), shape = CircleShape)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal = 24.dp, vertical = 8.dp)
            ) {
                MinMaxTemperature(
                    minTemperature = todayWeather.minTemperature,
                    maxTemperature = todayWeather.maxTemperature,
                    textColor = color,
                    fontSize = 16
                )
            }
        }
    }
}

@Preview(name = "Day Preview")
@Composable
private fun TemperatureDetailsDayPreview() {
    TemperatureDetailsCard(
        modifier = Modifier,
        currentWeather = CurrentWeatherUiState(
            temperature = "25",
            currentWeatherName = R.string.weather_clear_sky,
        ),
        todayWeather = DailyWeatherUiState(),
        color = DarkBlue,
    )
}

@Preview(name = "Night Preview")
@Composable
private fun TemperatureDetailsNightPreview() {
    TemperatureDetailsCard(
        modifier = Modifier,
        currentWeather = CurrentWeatherUiState(
            temperature = "25",
            currentWeatherName = R.string.weather_clear_sky,
        ),
        todayWeather = DailyWeatherUiState(),
        color = White,
    )
}