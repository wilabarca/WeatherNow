package com.example.weather.features.weather.domain.usecases


import com.example.weather.features.weather.domain.entities.City
import com.example.weather.features.weather.domain.repositories.WeatherRepository

class SearchCityUseCase(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(cityName: String): Result<List<City>> {
        return try {
            if (cityName.isBlank()) {
                Result.failure(Exception("El nombre de la ciudad no puede estar vacío"))
            } else {
                val cities = repository.searchCity(cityName)
                if (cities.isEmpty()) {
                    Result.failure(Exception("No se encontraron ciudades con ese nombre"))
                } else {
                    Result.success(cities)
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}