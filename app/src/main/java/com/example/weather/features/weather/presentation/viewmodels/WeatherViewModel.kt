package com.example.weather.features.weather.presentation.viewmodels


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weather.features.weather.domain.usecases.GetWeatherUseCase
import com.example.weather.features.weather.presentation.screens.WeatherUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val getWeatherUseCase: GetWeatherUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadWeather()
    }

    private fun loadWeather() {
        _uiState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            // Coordenadas de ejemplo (Tuxtla, Chiapas)
            val latitude = 16.75
            val longitude = -93.11

            val result = getWeatherUseCase(latitude, longitude)

            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { weather ->
                        currentState.copy(isLoading = false, weather = weather)
                    },
                    onFailure = { error ->
                        currentState.copy(isLoading = false, error = error.message)
                    }
                )
            }
        }
    }

    fun refreshWeather() {
        _uiState.update { it.copy(isRefreshing = true) }
        loadWeather()
    }
}