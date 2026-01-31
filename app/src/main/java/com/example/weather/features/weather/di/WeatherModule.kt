package com.example.weather.features.weather.di

import com.example.weather.features.weather.domain.usecases.GetWeatherUseCase
import com.example.weather.core.network.WeatherApiService
import com.example.weather.di.AppContainer
import com.example.weather.features.weather.presentation.viewmodels.WeatherViewModel
import com.example.weather.features.weather.presentation.viewmodels.WeatherViewModelFactory

class WeatherModule(
    private val appContainer: AppContainer
) {

    private fun provideGetWeatherUseCase(): GetWeatherUseCase {
        return GetWeatherUseCase(appContainer.weatherRepository)
    }

    fun provideWeatherViewModelFactory(): WeatherViewModelFactory {
        return WeatherViewModelFactory(
            getWeatherUseCase = provideGetWeatherUseCase()  // ✅ CORRECTO: sin mayúscula y sin "= ="
        )
    }
}