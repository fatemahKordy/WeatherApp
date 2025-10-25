package com.youssefmsaber.weatherapplication.presentation.composable.card

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.example.weatherapp.presentation.screen.components.text.MinMaxTemperature
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.Urbanist
import com.example.weatherapp.presentation.theme.White


@Composable
fun DayWeatherCard(
    modifier: Modifier = Modifier,
    dailyWeather: DailyWeatherUiState,
    isDay: Boolean = false
) {
    val textColor = if (!isDay) White else DarkBlue

    Box(
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(45.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = dailyWeather.dayName,
            style = TextStyle(
                color = textColor.copy(0.6f),
                fontFamily = Urbanist,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                letterSpacing = 0.25.sp
            ),
            modifier = Modifier.align(Alignment.CenterStart)
        )
        Image(
            painter = painterResource(id = dailyWeather.weatherImage),
            contentDescription = null,
            contentScale = ContentScale.FillHeight,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .align(Alignment.Center)
        )
        MinMaxTemperature(
            modifier = Modifier.align(Alignment.CenterEnd),
            minTemperature = dailyWeather.minTemperature,
            maxTemperature = dailyWeather.maxTemperature,
            textColor = textColor
        )
    }
}

@Preview("Day Preview")
@Composable
private fun DayWeatherCardDayPreview() {
    DayWeatherCard(
        dailyWeather = DailyWeatherUiState(
            dayName = "Sunday",
            minTemperature = "32.0 °C",
            maxTemperature = "34.0 °C",
        ),
        isDay = true
    )
}

@Preview("Night Preview")
@Composable
private fun DayWeatherCardNightPreview() {
    DayWeatherCard(
        dailyWeather = DailyWeatherUiState(
            dayName = "Sunday",
            minTemperature = "32.0 °C",
            maxTemperature = "34.0 °C",
            weatherImage = R.drawable.rain_slight_night
        )
    )
}