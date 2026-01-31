package com.example.weather.features.weather.domain.entities

data class Weather(
    val temperature: Double,
    val weatherCode: Int,
    val windSpeed: Double,
    val location: String,
    val humidity: Int,
    val feelsLike: Double,
    val precipitation: Double,
    val uvIndex: Int,
    val timestamp: String
)