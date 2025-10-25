package com.example.weatherapp.data.util

const val API_OPEN_METEO_URL = "https://api.open-meteo.com/v1/forecast"
const val CURRENT_PARAMS = "temperature_2m,weather_code,wind_speed_10m,relative_humidity_2m,precipitation_probability,uv_index,pressure_msl,apparent_temperature,is_day"
const val HOURLY_PARAMS = "temperature_2m,weather_code,is_day"
const val DAILY_PARAMS = "weather_code,temperature_2m_max,temperature_2m_min"



const val fullPath="https://api.open-meteo.com/v1/forecast?latitude=30.033333&longitude=31.233334&current=temperature_2m,weather_code,wind_speed_10m,relative_humidity_2m,precipitation_probability,uv_index,pressure_msl,apparent_temperature,is_day&start_date=2025-08-19&end_date=2025-08-26&hourly=temperature_2m,weather_code,is_day"

//https://api.open-meteo.com/v1/forecast?latitude=30.033333&longitude=31.233334&current=temperature_2m,weather_code,wind_speed_10m,relative_humidity_2m,precipitation_probability,uv_index,pressure_msl,apparent_temperature,is_day&start_date=2025-08-24&end_date=2025-08-32&hourly=temperature_2m,weather_code,is_day&daily=weather_code,temperature_2m_max,temperature_2m_min