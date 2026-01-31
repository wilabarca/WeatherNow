package com.example.weather.di

import android.content.Context
import com.example.weather.BuildConfig
import com.example.weather.core.network.WeatherApiService

import com.example.weather.features.weather.data.repositories.WeatherRepositoryImpl
import com.example.weather.features.weather.domain.repositories.WeatherRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val weatherApi: WeatherApiService by lazy {
        retrofit.create(WeatherApiService::class.java)
    }

    val weatherRepository: WeatherRepository by lazy {
        WeatherRepositoryImpl(weatherApi)
    }
}