package com.example.weatherapp

import android.app.Application
import com.example.weatherapp.di.LocationModule
import com.example.weatherapp.di.appModule
import com.example.weatherapp.di.ktorModule
import com.example.weatherapp.di.repositoryModule
import com.example.weatherapp.di.useCaseModule
import com.example.weatherapp.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MyWeatherApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MyWeatherApplication)
            modules(appModule, LocationModule, ktorModule, repositoryModule, useCaseModule,viewModelModule)
        }
    }
}