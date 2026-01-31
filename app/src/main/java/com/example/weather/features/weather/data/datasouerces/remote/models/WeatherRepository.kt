package com.example.weather.features.weather.data.datasouerces.remote.models

data class WeatherResponse(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val current_weather: CurrentWeatherDto,
    val hourly: HourlyWeatherDto
)

data class CurrentWeatherDto(
    val temperature: Double,
    val windspeed: Double,
    val weathercode: Int,
    val time: String
)

data class HourlyWeatherDto(
    val time: List<String>,
    val temperature_2m: List<Double>,
    val relative_humidity_2m: List<Int>,
    val apparent_temperature: List<Double>,
    val precipitation: List<Double>,
    val uv_index: List<Double>
)