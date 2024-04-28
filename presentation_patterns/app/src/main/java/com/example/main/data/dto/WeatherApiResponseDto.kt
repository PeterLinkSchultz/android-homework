package com.example.main.data.dto

import com.example.main.entity.WeatherApiResponse
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)

data class WeatherApiResponseDto(override val days: List<WeatherDetailDto>) : WeatherApiResponse
