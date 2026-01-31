package com.example.weather.features.weather.data.mappers

import com.example.weather.features.weather.data.dto.GeocodingResultDto
import com.example.weather.features.weather.domain.entities.City

fun GeocodingResultDto.toDomain(): City {
    return City(
        id = this.id,
        name = this.name,
        latitude = this.latitude,
        longitude = this.longitude,
        country = this.country,
        state = this.admin1
    )
}