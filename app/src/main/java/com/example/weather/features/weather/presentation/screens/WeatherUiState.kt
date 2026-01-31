package com.example.weather.features.weather.presentation.screens


import com.example.weather.features.weather.domain.entities.Weather

data class WeatherUiState(
    val isLoading: Boolean = false,
    val weather: Weather? = null,
    val error: String? = null,
    val isRefreshing: Boolean = false
)