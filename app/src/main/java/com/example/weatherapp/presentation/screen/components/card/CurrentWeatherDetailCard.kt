package com.youssefmsaber.weatherapplication.presentation.composable.card

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.R
import com.example.weatherapp.presentation.model.WeatherDetailUiModel
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.LightBlue
import com.example.weatherapp.presentation.theme.Urbanist


@Composable
fun CurrentWeatherDetailCard(
    modifier: Modifier = Modifier,
    weatherDetail: WeatherDetailUiModel,
    isDay: Boolean = true
) {
    val backgroundColor = if (!isDay) DarkBlue else White
    val textColor = if (!isDay) White else DarkBlue
    val borderColor = if (!isDay) White else DarkBlue
    Box(
        modifier = modifier
            .height(115.dp)
            .width(108.dp)
            .background(
                color = backgroundColor.copy(0.7f),
                shape = RoundedCornerShape(24.dp)
            )
            .border(
                width = 1.dp,
                color = borderColor.copy(0.08f),
                shape = RoundedCornerShape(24.dp)
            )

    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxSize()
                .padding(8.dp)
        ) {
            Icon(
                painter = painterResource(weatherDetail.icon),
                contentDescription = "${weatherDetail.title} icon",
                tint = LightBlue,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .size(32.dp)
            )
            Text(
                weatherDetail.value,
                style = TextStyle(
                    color = textColor.copy(0.87f),
                    fontFamily = Urbanist,
                    fontWeight = FontWeight.Medium,
                    fontSize = 20.sp,
                    letterSpacing = 0.25.sp
                ),
                modifier = Modifier.padding(bottom = 2.dp)
            )
            Text(
                weatherDetail.title,
                style = TextStyle(
                    color = textColor.copy(0.60f),
                    fontFamily = Urbanist,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    letterSpacing = 0.25.sp
                ),
            )
        }
    }
}

@Preview("Day Preview")
@Composable
private fun CurrentWeatherDetailCardDayPreview() {
    CurrentWeatherDetailCard(
        weatherDetail = WeatherDetailUiModel(
            title = "Wind",
            value = "20 km/h",
            icon = R.drawable.fast_wind_icon
        )
    )
}

@Preview("Night Preview")
@Composable
private fun CurrentWeatherDetailCardNightPreview() {
    CurrentWeatherDetailCard(
        weatherDetail = WeatherDetailUiModel(
            title = "Wind",
            value = "20 km/h",
            icon = R.drawable.fast_wind_icon
        ),
        isDay = false
    )
}