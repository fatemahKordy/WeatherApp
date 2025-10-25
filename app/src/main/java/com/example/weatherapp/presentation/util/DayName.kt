package com.example.weatherapp.presentation.util

import kotlinx.datetime.LocalDate
import kotlinx.datetime.format.*
import java.util.Locale

fun getDayName(dateString: String): String {
    // Define input format: yyyy-MM-dd
    val inputFormatter = LocalDate.Format {
        year(); char('-'); monthNumber(); char('-'); dayOfMonth()
    }

    // Parse the input date
    val date = LocalDate.parse(dateString, inputFormatter)

    // Map Kotlinx-datetime DayOfWeek → localized day name
    val dayOfWeek = date.dayOfWeek //The whole word is capital letters
    return dayOfWeek.name.lowercase()
        .replaceFirstChar { it.titlecase(Locale.getDefault()) }//convert the first character to uppercase if the language supports it
}
