package com.example.weatherapp.data.util

import kotlinx.datetime.*
import kotlinx.datetime.format.*

object TimeFormatter {

    fun dateFormatter(): Pair<String, String> {
        val today = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date
        val endDate = today.plus(DatePeriod(days = 7))

        val formatter = LocalDate.Format {
            year(); char('-'); monthNumber(); char('-'); dayOfMonth()
        }

        val startDateStr = today.format(formatter)
        val endDateStr = endDate.format(formatter)

        return Pair(startDateStr, endDateStr)
    }


    fun hourFormatter(hour: String): String {
        // Input format: 2025-08-19T06:00 (ISO-like)
        val inputFormatter = LocalDateTime.Format {
            year(); char('-'); monthNumber(); char('-'); dayOfMonth()
            char('T')
            hour(); char(':'); minute()
        }

        val outputFormatter = LocalDateTime.Format {
            hour(); char(':'); minute()
        }

        val dateTime = runCatching { LocalDateTime.parse(hour, inputFormatter) }.getOrNull()
        return dateTime?.format(outputFormatter) ?: ""
    }
}


