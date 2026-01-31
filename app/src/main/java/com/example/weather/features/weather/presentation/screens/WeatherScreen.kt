package com.example.weather.features.weather.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weather.features.weather.presentation.components.*
import com.example.weather.features.weather.presentation.viewmodels.WeatherViewModel
import com.example.weather.features.weather.presentation.viewmodels.WeatherViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    factory: WeatherViewModelFactory
) {
    val viewModel: WeatherViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Clima", fontWeight = FontWeight.ExtraBold) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Campo de búsqueda
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                    if (it.length >= 3) {
                        viewModel.searchCity(it)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Buscar ciudad...") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Buscar")
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = {
                            searchQuery = ""
                            viewModel.clearSearch()
                        }) {
                            Icon(Icons.Default.Clear, contentDescription = "Limpiar")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Box(modifier = Modifier.fillMaxSize()) {
                when {
                    uiState.isSearching -> {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }
                    uiState.searchResults.isNotEmpty() -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(horizontal = 16.dp)
                        ) {
                            items(uiState.searchResults) { city ->
                                CityResultItem(
                                    city = city,
                                    onClick = {
                                        searchQuery = ""
                                        viewModel.selectCity(city.latitude, city.longitude)
                                    }
                                )
                            }
                        }
                    }
                    uiState.isLoading -> {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }
                    uiState.error != null -> {
                        Text(
                            text = uiState.error ?: "Error",
                            modifier = Modifier.align(Alignment.Center),
                            color = Color.Red
                        )
                    }
                    uiState.weather != null -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(8.dp)
                        ) {
                            item {
                                // Tarjeta principal mejorada
                                WeatherCardEnhanced(weather = uiState.weather!!)
                            }

                            item {
                                // Pronóstico por hora (datos simulados)
                                val hourlyData = generateMockHourlyData(uiState.weather!!.temperature.toInt())
                                HourlyForecastCard(hourlyData = hourlyData)
                            }

                            item {
                                // Grid de detalles
                                WeatherDetailsGrid(weather = uiState.weather!!)
                            }
                        }
                    }
                }
            }
        }
    }
}

// Función auxiliar para generar datos de ejemplo
fun generateMockHourlyData(currentTemp: Int): List<HourlyWeather> {
    return listOf(
        HourlyWeather("Ahora", currentTemp, 0),
        HourlyWeather("+1h", currentTemp + 1, 1),
        HourlyWeather("+2h", currentTemp + 2, 2),
        HourlyWeather("+3h", currentTemp + 1, 3),
        HourlyWeather("+4h", currentTemp - 1, 45),
        HourlyWeather("+5h", currentTemp - 2, 51),
        HourlyWeather("+6h", currentTemp - 3, 61)
    )
}