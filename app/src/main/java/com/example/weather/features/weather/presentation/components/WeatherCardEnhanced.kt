package com.example.weather.features.weather.presentation.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weather.features.weather.domain.entities.Weather

@Composable
fun WeatherCardEnhanced(
    weather: Weather,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
            .height(220.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF4A90E2),
                            Color(0xFF63B4F6),
                            Color(0xFF90CAF9)
                        )
                    )
                )
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Ubicación
                Column {
                    Text(
                        text = weather.location,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = weather.timestamp,
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }

                // Temperatura central
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Temperatura
                    Column {
                        Text(
                            text = "${weather.temperature.toInt()}°",
                            fontSize = 72.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Sensación ${weather.feelsLike.toInt()}°",
                            fontSize = 16.sp,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }

                    // Icono del clima
                    Text(
                        text = getWeatherEmoji(weather.weatherCode),
                        fontSize = 64.sp
                    )
                }

                // Información adicional
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    WeatherInfo(icon = "💨", value = "${weather.windSpeed.toInt()} km/h")
                    WeatherInfo(icon = "💧", value = "${weather.humidity}%")
                    WeatherInfo(icon = "☀️", value = "UV ${weather.uvIndex}")
                }
            }
        }
    }
}

@Composable
fun WeatherInfo(icon: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text = icon, fontSize = 20.sp)
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = value,
            fontSize = 14.sp,
            color = Color.White,
            fontWeight = FontWeight.Medium
        )
    }
}

fun getWeatherEmoji(code: Int): String {
    return when (code) {
        0 -> "☀️"           // Despejado
        1, 2, 3 -> "⛅"     // Parcialmente nublado
        45, 48 -> "🌫️"     // Niebla
        51, 53, 55 -> "🌧️" // Llovizna
        61, 63, 65 -> "🌧️" // Lluvia
        71, 73, 75 -> "❄️" // Nieve
        95, 96, 99 -> "⛈️" // Tormenta
        else -> "🌤️"
    }
}