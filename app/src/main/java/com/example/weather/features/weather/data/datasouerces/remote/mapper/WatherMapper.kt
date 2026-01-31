package com.example.weather.features.weather.data.datasouerces.remote.mapper

import com.example.weather.features.weather.data.datasouerces.remote.models.WeatherResponse
import com.example.weather.features.weather.domain.entities.Weather

fun WeatherResponse.toDomain(locationName: String = ""): Weather {
    return Weather(
        temperature = this.current_weather.temperature,
        weatherCode = this.current_weather.weathercode,
        windSpeed = this.current_weather.windspeed,
        location = locationName.ifBlank { "${this.latitude}, ${this.longitude}" },
        humidity = this.hourly.relative_humidity_2m[0],
        feelsLike = this.hourly.apparent_temperature[0],
        precipitation = this.hourly.precipitation[0],
        uvIndex = this.hourly.uv_index[0].toInt(),
        timestamp = this.current_weather.time
    )
}