package com.youssefmsaber.weatherapplication.presentation.composable.section

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import com.example.weatherapp.R
import com.example.weatherapp.presentation.model.CurrentWeatherUiState
import com.example.weatherapp.presentation.model.DailyWeatherUiState
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.White
import com.example.weatherapp.presentation.util.animateAlignmentAsState
import com.youssefmsaber.weatherapplication.presentation.composable.card.CurrentWeatherCard
import com.youssefmsaber.weatherapplication.presentation.composable.card.TemperatureDetailsCard


@Composable
fun CurrentWeatherSection(
    modifier: Modifier = Modifier,
    scrollProgress: Float,
    currentWeather: CurrentWeatherUiState,
    todayWeather: DailyWeatherUiState,
    color: Color
) {
    val easedScrollProgress = scrollProgress.coerceIn(0f, 1f)

    val animatedHeight by animateDpAsState(
        targetValue = lerp(355.dp, 150.dp, easedScrollProgress),
        label = "AnimatedBoxHeight"
    )

    val currentWeatherTargetAlignment =
        if (easedScrollProgress < 0.4f) Alignment.TopCenter else Alignment.CenterStart

    val temperatureDetailsTargetAlignment =
        if (easedScrollProgress < 0.4f) Alignment.BottomCenter else Alignment.CenterEnd

    val currentWeatherAlignment by animateAlignmentAsState(currentWeatherTargetAlignment)
    val temperatureDetailsAlignment by animateAlignmentAsState(temperatureDetailsTargetAlignment)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(animatedHeight)
            .padding(horizontal = 12.dp)
    ) {
        CurrentWeatherCard(
            scrollProgress = easedScrollProgress,
            image = currentWeather.currentWeatherImage,
            isDay = currentWeather.isDay,
            modifier = Modifier.align(currentWeatherAlignment)
        )

        TemperatureDetailsCard(
            currentWeather = currentWeather,
            todayWeather = todayWeather,
            color = color,
            modifier = Modifier.align(temperatureDetailsAlignment)
        )
    }
}

@Preview(name = "Day Preview")
@Composable
private fun CurrentWeatherSectionDayPreview() {
    CurrentWeatherSection(
        scrollProgress = 0f,
        currentWeather = CurrentWeatherUiState(
            temperature = "25",
            currentWeatherName = R.string.weather_clear_sky,
            isDay = true
        ),
        todayWeather = DailyWeatherUiState(),
        color = DarkBlue
    )
}

@Preview(name = "Night Preview")
@Composable
private fun CurrentWeatherSectionNightPreview() {
    CurrentWeatherSection(
        scrollProgress = 0f,
        currentWeather = CurrentWeatherUiState(
            currentWeatherImage = R.drawable.clear_sky_night,
            temperature = "25",
            currentWeatherName = R.string.weather_clear_sky,
            isDay = false
        ),
        todayWeather = DailyWeatherUiState(),
        color = White
    )
}