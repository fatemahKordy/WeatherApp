package com.example.weatherapp.presentation.screen.components.text

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.White

@Composable
fun MinMaxTemperature(
    modifier: Modifier = Modifier,
    minTemperature: String,
    maxTemperature: String,
    textColor: Color,
    fontSize: Int = 14
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement =     Arrangement.spacedBy(4.dp),
        modifier = modifier.height(24.dp)
    ) {
        TemperatureValuesText(maxTemperature.toString(), textColor, isMax = true, fontSize)
        Box(
            modifier = Modifier
                .padding(vertical = 2.dp)
                .fillMaxHeight()
                .width(0.5.dp)
                .clip(RoundedCornerShape(50))
                .background(textColor.copy(0.24f))
        )
        TemperatureValuesText(minTemperature.toString(), textColor, false, fontSize)
    }
}

@Preview("Day Preview")
@Composable
private fun MinMaxTemperatureDayPreview() {
    MinMaxTemperature(
        minTemperature = "32.0 °C",
        maxTemperature = "32.0 °C",
        textColor = DarkBlue
    )
}

@Preview("Night Preview")
@Composable
private fun MinMaxTemperatureNightPreview() {
    MinMaxTemperature(
        minTemperature = "32.0 °C",
        maxTemperature = "32.0 °C",
        textColor = White
    )
}