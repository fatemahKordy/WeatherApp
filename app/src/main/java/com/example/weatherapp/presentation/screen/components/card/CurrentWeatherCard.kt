package com.youssefmsaber.weatherapplication.presentation.composable.card

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import com.example.weatherapp.R
import com.example.weatherapp.presentation.theme.LightBlurBackground
import com.example.weatherapp.presentation.util.dropShadow


@Composable
fun CurrentWeatherCard(
    scrollProgress: Float,
    modifier: Modifier = Modifier,
    image: Int,
    isDay: Boolean = true
) {

    val backgroundColor = if (isDay) LightBlurBackground else Color.Black

    val imageHeight = lerp(200.dp, 112.dp, scrollProgress)
    val imageWidth = lerp(220.dp, 124.dp, scrollProgress)

    Box(
        modifier,
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = image),
            contentDescription = "Current Weather Image",
            contentScale = ContentScale.FillBounds,
            modifier = modifier
                .height(imageHeight)
                .width(imageWidth)
                .dropShadow(
                    shape = CircleShape,
                    color = backgroundColor,
                    blur = 10.dp,
                    spread = 1.dp
                )
        )
    }
}

@Preview("Day Preview")
@Composable
private fun CurrentWeatherCardDayPreview() {
    CurrentWeatherCard(
        scrollProgress = 0.5f,
        image = R.drawable.clear_sky_day
    )
}

@Preview("Night Preview")
@Composable
private fun CurrentWeatherCardNightPreview() {
    CurrentWeatherCard(
        scrollProgress = 0.5f,
        image = R.drawable.clear_sky_night,
        isDay = false
    )
}