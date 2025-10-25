package com.youssefmsaber.weatherapplication.presentation.composable.card

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.R
import com.example.weatherapp.presentation.model.DailyWeatherUiState
import com.example.weatherapp.presentation.model.HourlyWeatherUiState
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.Urbanist
import com.example.weatherapp.presentation.theme.White


@Composable
fun HourlyWeatherCard(
    modifier: Modifier = Modifier,
    weather: HourlyWeatherUiState,
    isDay: Boolean = true
) {
    val backgroundColor = if (isDay != true) DarkBlue else White
    val borderColor = if (isDay != true) White else DarkBlue
    val textColor = if (isDay != true) White else DarkBlue

    Box(
        modifier = modifier
            .height(132.dp)
            .width(88.dp)
    ) {
        Box(
            modifier = Modifier
                .height(120.dp)
                .fillMaxWidth()
                .background(backgroundColor.copy(0.7f), RoundedCornerShape(20.dp))
                .align(Alignment.BottomCenter)
                .border(1.dp, color = borderColor.copy(0.08f), shape = RoundedCornerShape(20.dp))
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxSize()
                .padding(horizontal = 12.dp)
                .padding(bottom = 16.dp)
        ) {
            Image(
                painter = painterResource(id = weather.weatherImage),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .width(64.dp)
                    .height(58.dp)
            )
            Text(
                weather.temperature.toString(),
                style = TextStyle(
                    color = textColor.copy(0.87f),
                    fontFamily = Urbanist,
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp,
                    letterSpacing = 0.25.sp
                ),
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Text(
                weather.time,
                style = TextStyle(
                    color = textColor.copy(0.60f),
                    fontFamily = Urbanist,
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                )
            )
        }
    }
}

@Preview("Day Preview")
@Composable
private fun HourlyWeatherDayPreview() {
    HourlyWeatherCard(
        weather = HourlyWeatherUiState(
            weatherImage = R.drawable.clear_sky_day,
            temperature = "12.0 °C",
            time = "12:00",
            isDay = true
        )
    )
}

@Preview("Night Preview")
@Composable
private fun HourlyWeatherNightPreview() {
    HourlyWeatherCard(
        weather = HourlyWeatherUiState(
            weatherImage = R.drawable.clear_sky_night,
            temperature = "12.0 °C",
            time = "12:00",
        ),
        isDay = false
    )
}