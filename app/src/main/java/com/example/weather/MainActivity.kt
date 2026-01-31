package com.example.weather

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.weather.di.AppContainer
import com.example.weather.features.weather.di.WeatherModule

import com.example.weather.features.weather.presentation.screens.WeatherScreen
import com.example.weather.core.theme.WeatherTheme

class MainActivity : ComponentActivity() {

    private lateinit var appContainer: AppContainer
    private lateinit var weatherModule: WeatherModule

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializar dependencias
        appContainer = AppContainer(this)
        weatherModule = WeatherModule(appContainer)

        enableEdgeToEdge()
        setContent {
            WeatherTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WeatherScreen(
                        factory = weatherModule.provideWeatherViewModelFactory()
                    )
                }
            }
        }
    }
}