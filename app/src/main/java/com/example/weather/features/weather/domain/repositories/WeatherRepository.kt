package com.example.weather.features.weather.domain.repositories

import com.example.weather.features.weather.domain.entities.Weather

interface WeatherRepository {
    suspend fun getWeather(latitude: Double, longitude: Double): Weather
}