package com.example.weather.features.weather.di

import com.example.weather.di.AppContainer
import com.example.weather.features.weather.domain.usecases.GetWeatherUseCase
import com.example.weather.features.weather.domain.usecases.SearchCityUseCase
import com.example.weather.features.weather.presentation.viewmodels.WeatherViewModelFactory

class WeatherModule(
    private val appContainer: AppContainer
) {

    private fun provideGetWeatherUseCase(): GetWeatherUseCase {
        return GetWeatherUseCase(appContainer.weatherRepository)
    }

    private fun provideSearchCityUseCase(): SearchCityUseCase {
        return SearchCityUseCase(appContainer.weatherRepository)
    }

    fun provideWeatherViewModelFactory(): WeatherViewModelFactory {
        return WeatherViewModelFactory(
            getWeatherUseCase = provideGetWeatherUseCase(),
            searchCityUseCase = provideSearchCityUseCase()  // ← CORREGIDO: sin () antes del =
        )
    }
}