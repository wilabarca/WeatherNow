package com.example.weather.features.weather.presentation.viewmodels

import com.example.weather.features.weather.domain.entities.City
import com.example.weather.features.weather.domain.entities.Weather

data class WeatherUiState(
    val isLoading: Boolean = false,
    val weather: Weather? = null,
    val error: String? = null,
    val isRefreshing: Boolean = false,
    val isSearching: Boolean = false,
    val searchResults: List<City> = emptyList()
)