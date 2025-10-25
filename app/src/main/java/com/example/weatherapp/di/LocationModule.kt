package com.example.weatherapp.di

import com.example.weatherapp.data.GoogleLocationServiceImp
import com.example.weatherapp.domain.GoogleLocationService
import com.google.android.gms.location.LocationServices
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module


val LocationModule = module {

    single {
        LocationServices.getFusedLocationProviderClient(androidContext())
    }

    single<GoogleLocationService> {
        GoogleLocationServiceImp(
            fusedLocationClient = get(),
            context = androidContext()
        )
    }

}