package com.example.weatherapp.di

import com.example.weatherapp.domain.usecase.GetWeatherUseCase
import org.koin.dsl.module

val useCaseModule = module {

    single { GetWeatherUseCase(get(), get()) }
}