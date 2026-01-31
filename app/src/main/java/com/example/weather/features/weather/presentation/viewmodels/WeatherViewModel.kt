package com.example.weather.features.weather.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weather.features.weather.domain.usecases.GetWeatherUseCase
import com.example.weather.features.weather.domain.usecases.SearchCityUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val getWeatherUseCase: GetWeatherUseCase,
    private val searchCityUseCase: SearchCityUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadWeather()
    }

    private fun loadWeather(latitude: Double = 16.75, longitude: Double = -93.11) {
        _uiState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            val result = getWeatherUseCase(latitude, longitude)

            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { weather ->
                        currentState.copy(isLoading = false, weather = weather, error = null)
                    },
                    onFailure = { error ->
                        currentState.copy(isLoading = false, error = error.message)
                    }
                )
            }
        }
    }

    fun searchCity(cityName: String) {
        if (cityName.isBlank()) return

        _uiState.update { it.copy(isSearching = true) }

        viewModelScope.launch {
            val result = searchCityUseCase(cityName)

            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { cities ->
                        currentState.copy(isSearching = false, searchResults = cities, error = null)
                    },
                    onFailure = { error ->
                        currentState.copy(isSearching = false, error = error.message)
                    }
                )
            }
        }
    }

    fun selectCity(latitude: Double, longitude: Double) {
        _uiState.update { it.copy(searchResults = emptyList()) }
        loadWeather(latitude, longitude)
    }

    fun clearSearch() {
        _uiState.update { it.copy(searchResults = emptyList(), error = null) }
    }

    fun refreshWeather() {
        _uiState.update { it.copy(isRefreshing = true) }
        loadWeather()
    }
}