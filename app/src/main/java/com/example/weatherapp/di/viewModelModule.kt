package com.example.weatherapp.di

import com.example.weatherapp.presentation.screen.WeatherViewModel
import org.koin.dsl.module

val viewModelModule= module {
    single<WeatherViewModel> { WeatherViewModel(get()) }

}