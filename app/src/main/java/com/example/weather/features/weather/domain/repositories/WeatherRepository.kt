package com.example.weather.features.weather.domain.repositories

import com.example.weather.features.weather.domain.entities.City
import com.example.weather.features.weather.domain.entities.Weather

interface WeatherRepository {
    suspend fun getWeather(latitude: Double, longitude: Double): Weather
    suspend fun searchCity(cityName: String): List<City>
}