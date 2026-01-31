package com.example.weather.features.weather.data.repositories

import com.example.weather.core.network.GeocodingApiService
import com.example.weather.core.network.WeatherApiService
import com.example.weather.features.weather.data.datasouerces.remote.mapper.toDomain
import com.example.weather.features.weather.data.mappers.toDomain
import com.example.weather.features.weather.domain.entities.City
import com.example.weather.features.weather.domain.entities.Weather
import com.example.weather.features.weather.domain.repositories.WeatherRepository

class WeatherRepositoryImpl(
    private val weatherApi: WeatherApiService,
    private val geocodingApi: GeocodingApiService
) : WeatherRepository {

    override suspend fun getWeather(latitude: Double, longitude: Double): Weather {
        val response = weatherApi.getWeather(
            latitude = latitude,
            longitude = longitude
        )
        return response.toDomain()
    }

    override suspend fun searchCity(cityName: String): List<City> {
        val response = geocodingApi.searchCity(cityName)
        return response.results?.map { it.toDomain() } ?: emptyList()
    }
}