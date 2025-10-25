package com.example.weatherapp.presentation.screen.components.text

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.R
import com.example.weatherapp.presentation.theme.DarkBlue
import com.example.weatherapp.presentation.theme.Urbanist

@Composable
fun GovernmentText(
    color: Color,
    government: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(R.drawable.location_title_icon),
            contentDescription = "Location Icon",
            tint = color,
            modifier = Modifier
                .size(24.dp)
                .padding(end = 4.dp)
        )
        Text(
            text = government,
            style = TextStyle(
                color = color,
                fontFamily = Urbanist,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.25.sp
            )
        )
    }
}

@Preview("Day Preview")
@Composable
fun GovernmentTextDayPreview() {
    GovernmentText(
        DarkBlue,
        "Ismailia"
    )
}


@Preview("Night Preview")
@Composable
fun GovernmentTextNightPreview() {
    GovernmentText(
        White,
        "Ismailia"
    )
}