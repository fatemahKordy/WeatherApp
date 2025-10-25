package com.example.weatherapp.data.dto.mapper

import com.example.weatherapp.domain.model.enums.WeatherState

val weatherCodeMap = mapOf(
0 to WeatherState.CLEAR_SKY,
1 to WeatherState.MAINLY_CLEAR,
2 to WeatherState.PARTLY_CLOUDY,
3 to WeatherState.OVERCAST,
45 to WeatherState.FOG,
48 to WeatherState.DEPOSITING_RIME_FOG,
51 to WeatherState.DRIZZLE_LIGHT,
53 to WeatherState.DRIZZLE_MODERATE,
55 to WeatherState.DRIZZLE_DENSE,
56 to WeatherState.FREEZING_DRIZZLE_LIGHT,
57 to WeatherState.FREEZING_DRIZZLE_DENSE ,
61 to WeatherState.SLIGHT_RAIN,
63 to WeatherState.MODERATE_RAIN,
65 to WeatherState.HEAVY_RAIN,
66 to WeatherState.LIGHT_FREEZING_RAIN,
67 to WeatherState.HEAVY_INTENSITY_FREEZING_RAIN,
71 to WeatherState.SLIGHT_SNOW_FALL,
73 to WeatherState.MODERATE_SNOW_FALL,
75 to WeatherState.HEAVY_SNOW_FALL,
77 to WeatherState.SNOW_GRAINS,
80 to WeatherState.SLIGHT_RAIN_SHOWERS,
81 to WeatherState.MODERATE_RAIN_SHOWERS,
82 to WeatherState.VIOLENT_RAIN_SHOWERS,
85 to WeatherState.SLIGHT_SNOW_SHOWERS,
86 to WeatherState.HEAVY_SNOW_SHOWERS,
95 to WeatherState.SLIGHT_MODERATE_THUNDERSTORM,
96 to WeatherState.SLIGHT_HAIL_THUNDERSTORM,
99 to WeatherState.HEAVY_HAIL_THUNDERSTORM
)

fun weatherCodeMapper(code: Int): WeatherState = weatherCodeMap[code] ?: WeatherState.UNKNOWN