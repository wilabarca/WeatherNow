package com.example.weather.features.weather.domain.usecases

import com.example.weather.features.weather.domain.entities.Weather
import com.example.weather.features.weather.domain.repositories.WeatherRepository

class GetWeatherUseCase(
    private val repository: WeatherRepository
) {

    suspend operator fun invoke(latitude: Double, longitude: Double): Result<Weather> {
        return try {
            val weather = repository.getWeather(latitude, longitude)

            // Validar que los datos sean válidos
            if (weather.temperature < -100 || weather.temperature > 100) {
                Result.failure(Exception("Temperatura fuera de rango válido"))
            } else if (weather.location.isBlank()) {
                Result.failure(Exception("Ubicación no válida"))
            } else {
                Result.success(weather)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}