package com.example.weather.features.weather.data.repositories


import com.example.weather.core.network.WeatherApiService
import com.example.weather.features.weather.data.datasouerces.remote.mapper.toDomain
import com.example.weather.features.weather.domain.entities.Weather
import com.example.weather.features.weather.domain.repositories.WeatherRepository


class WeatherRepositoryImpl(
    private val api: WeatherApiService
) : WeatherRepository {

    override suspend fun getWeather(latitude: Double, longitude: Double): Weather {
        val response = api.getWeather(
            latitude = latitude,
            longitude = longitude
        )

        return response.toDomain()
    }
}