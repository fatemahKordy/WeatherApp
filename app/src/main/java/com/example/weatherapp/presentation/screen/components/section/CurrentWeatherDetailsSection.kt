package com.youssefmsaber.weatherapplication.presentation.composable.section

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.weatherapp.R
import com.example.weatherapp.domain.model.enums.WeatherState
import com.example.weatherapp.presentation.model.CurrentWeatherUiState
import com.example.weatherapp.presentation.model.WeatherDetailUiModel
import com.youssefmsaber.weatherapplication.presentation.composable.card.CurrentWeatherDetailCard


@Composable
fun CurrentWeatherDetailsSection(
    modifier: Modifier = Modifier,
    currentWeather: CurrentWeatherUiState
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 108.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        contentPadding = PaddingValues(vertical = 24.dp, horizontal = 12.dp),
        modifier = modifier
            .heightIn(max = 600.dp)
            .fillMaxWidth()
    ) {
        items(currentWeather.details) {
            CurrentWeatherDetailCard(
                weatherDetail = it,
                isDay = currentWeather.isDay
            )
        }
    }
}

@Preview("Day Preview")
@Composable
private fun CurrentWeatherDetailsSectionDayPreview() {
    CurrentWeatherDetailsSection(
        currentWeather = CurrentWeatherUiState(
            isDay = true,
            temperature = "25",
            currentWeatherName = R.string.weather_clear_sky,
            details = listOf(
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
            )
        )
    )
}


@Preview(name = "Night Preview")
@Composable
private fun CurrentWeatherDetailsSectionNightPreview() {
    CurrentWeatherDetailsSection(
        currentWeather = CurrentWeatherUiState(
            isDay = false,
            temperature = "25",
            currentWeatherName = WeatherState.CLEAR_SKY.stringResource,
            details = listOf(
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
                WeatherDetailUiModel(
                    title = "humidity",
                    value = "24 %",
                    icon = R.drawable.humidity_icon,
                ),
            )
        )
    )
}