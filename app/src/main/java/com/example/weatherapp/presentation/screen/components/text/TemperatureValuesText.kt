package com.example.weatherapp.presentation.screen.components.text

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.R
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.Urbanist
import com.example.weatherapp.presentation.theme.White

@Composable
fun TemperatureValuesText(
    temperature: String,
    color: Color,
    isMax: Boolean,
    fontSize: Int = 16
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(if (isMax) R.drawable.max_arrow_up else R.drawable.min_arrow_down),
            contentDescription = "max temperature",
            tint = color.copy(0.87f),
            modifier = Modifier.size(12.dp)
        )
        Text(
            temperature,
            style = TextStyle(
                color = color.copy(0.87f),
                fontFamily = Urbanist,
                fontWeight = FontWeight.Medium,
                fontSize = fontSize.sp,
                letterSpacing = 0.25.sp
            )
        )
    }
}

@Preview("Day Preview")
@Composable
private fun TemperatureValuesTextDayPreview() {
    TemperatureValuesText(
        temperature = "32",
        color = DarkBlue,
        isMax = false
    )
}


@Preview("Night Preview")
@Composable
private fun TemperatureValuesTextNightPreview() {
    TemperatureValuesText(
        temperature = "32",
        color = White,
        isMax = false
    )
}