package com.example.weatherapp.presentation.screen

import android.annotation.SuppressLint
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.weatherapp.R
import com.example.weatherapp.domain.model.enums.WeatherState
import com.example.weatherapp.presentation.model.CurrentWeatherUiState
import com.example.weatherapp.presentation.model.DailyWeatherUiState
import com.example.weatherapp.presentation.model.HourlyWeatherUiState
import com.example.weatherapp.presentation.model.WeatherDetailUiModel
import com.example.weatherapp.presentation.model.WeatherUiState
import com.example.weatherapp.presentation.model.toWeatherUiState
import com.example.weatherapp.presentation.screen.components.text.GovernmentText
import com.example.weatherapp.presentation.theme.DarkBackground
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.LightBackground
import com.youssefmsaber.weatherapplication.presentation.composable.section.CurrentWeatherDetailsSection
import com.youssefmsaber.weatherapplication.presentation.composable.section.CurrentWeatherSection
import com.youssefmsaber.weatherapplication.presentation.composable.section.ForecastWeatherSection
import com.youssefmsaber.weatherapplication.presentation.composable.section.TodayWeatherSection
import org.koin.androidx.compose.koinViewModel
import androidx.compose.foundation.layout.systemBarsPadding


@Composable
fun WeatherScreen(viewModel: WeatherViewModel = koinViewModel()) {

    val uiState by viewModel.weatherData.collectAsState()

    Crossfade(targetState = uiState, label = "WeatherUiStateFade") { state ->
        when (state) {
            is UiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier
                        .fillMaxSize()
                        .wrapContentSize()
                )
            }

            is UiState.Error -> {
                Text("Error: ${state.message}", color = Color.Red)
            }

            is UiState.Success -> {
                val weatherUiData = state.data.toWeatherUiState()
                WeatherScreenContent(weatherUiData)
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
private fun WeatherScreenContent(weatherUiState: WeatherUiState) {
    val scrollState = rememberScrollState()

    val rawScroll = scrollState.value.toFloat()

    val maxScrollPx = 120f
    val scrollProgress = (rawScroll / maxScrollPx).coerceIn(0f, 1f)

    //val scheme = MaterialTheme.colorScheme
    val textColor = if (!weatherUiState.currentWeather.isDay) White else DarkBlue

    Scaffold (
        modifier = Modifier.systemBarsPadding()  // edge-to-edge safety
    ){ innerPadding ->

        BoxWithConstraints {
            val height = constraints.maxHeight.toFloat()
            Column(

                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .padding(innerPadding)
                    .verticalScroll(state = scrollState)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = if (weatherUiState.currentWeather.isDay) LightBackground else DarkBackground,
                            endY = height * 1.25f
                        )
                    )
                    .padding(top = 24.dp)
            ) {

                GovernmentText(
                    color = textColor,
                    government = weatherUiState.government
                )

                CurrentWeatherSection(
                    scrollProgress = scrollProgress,
                    currentWeather = weatherUiState.currentWeather,
                    todayWeather = weatherUiState.dailyWeather[0],
                    color = textColor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp)
                )

                CurrentWeatherDetailsSection(currentWeather = weatherUiState.currentWeather)

                TodayWeatherSection(
                    color = textColor,
                    hourlyWeather = weatherUiState.hourlyWeather,
                    isDay = weatherUiState.currentWeather.isDay
                )

                ForecastWeatherSection(
                    color = textColor,
                    dailyWeather = weatherUiState.dailyWeather,
                    isDay = weatherUiState.currentWeather.isDay
                )
            }
        }
    }
}


@Preview(name = "Day Preview",showSystemUi = true, device = "spec:width=411dp,height=891dp")
@Composable
fun WeatherScreenDayPreview() {
    WeatherScreenContent(
        weatherUiState = WeatherUiState(
            currentWeather = CurrentWeatherUiState(
                temperature = "25",
                currentWeatherName = WeatherState.CLEAR_SKY.stringResource,
                currentWeatherImage = WeatherState.CLEAR_SKY.getIconResource( isDay = true),
                details = listOf(
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                ),
                isDay = true
            ),
            dailyWeather = listOf(
                DailyWeatherUiState(),
                DailyWeatherUiState(),
                DailyWeatherUiState(),
                DailyWeatherUiState(),
                DailyWeatherUiState(),
                DailyWeatherUiState(),
                DailyWeatherUiState(),
            ),
            hourlyWeather = listOf(
                HourlyWeatherUiState(
                    weatherImage = R.drawable.clear_sky_day,
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
                HourlyWeatherUiState(
                    weatherImage = R.drawable.clear_sky_day,
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
                HourlyWeatherUiState(
                    weatherImage = R.drawable.clear_sky_day,
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
                HourlyWeatherUiState(
                    weatherImage = R.drawable.clear_sky_day,
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
                HourlyWeatherUiState(
                    weatherImage = R.drawable.clear_sky_day,
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
                HourlyWeatherUiState(
                    weatherImage = R.drawable.clear_sky_day,
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
            ),
            government = "Ismailia"
        )
    )
}

@Preview(name = "Night Preview",showSystemUi = true, device = "spec:width=411dp,height=891dp")
@Composable
fun WeatherScreenNightPreview() {
    WeatherScreenContent(
        weatherUiState = WeatherUiState(
            currentWeather = CurrentWeatherUiState(
                temperature = "25",
                currentWeatherName = WeatherState.CLEAR_SKY.stringResource,
                currentWeatherImage = WeatherState.CLEAR_SKY.getIconResource( isDay = false),
                details = listOf(
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                    WeatherDetailUiModel(
                        title = "Humidity",
                        value = "80%",
                        icon = R.drawable.humidity_icon
                    ),
                ),
                isDay = false
            ),
            dailyWeather = listOf(
                DailyWeatherUiState(weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false)),
                DailyWeatherUiState(weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false)),
                DailyWeatherUiState(weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false)),
                DailyWeatherUiState(weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false)),
                DailyWeatherUiState(weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false)),
                DailyWeatherUiState(weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false)),
                DailyWeatherUiState(weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false)),
            ),
            hourlyWeather = listOf(
                HourlyWeatherUiState(
                    weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false),
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
                HourlyWeatherUiState(
                    weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false),
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
                HourlyWeatherUiState(
                    weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false),
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
                HourlyWeatherUiState(
                    weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false),
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
                HourlyWeatherUiState(
                    weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false),
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
                HourlyWeatherUiState(
                    weatherImage = WeatherState.CLEAR_SKY.getIconResource(isDay = false),
                    temperature = "12.0 °C",
                    time = "12:00",
                    isDay = true
                ),
            ),
            government = "Ismailia"
        )
    )
}