package com.example.weatherapp.domain

import com.example.weatherapp.domain.model.Location

interface GoogleLocationService  {
    suspend fun getCurrentLocation(): Location
}