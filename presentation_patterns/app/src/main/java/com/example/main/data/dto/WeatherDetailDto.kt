package com.example.main.data.dto

import com.example.main.entity.WeatherDetail
import com.example.main.entity.room.WeatherInfo
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class WeatherDetailDto(override val datetime: String, override val temp: Double) : WeatherDetail
fun WeatherDetailDto.toWeatherInfo(city: String): WeatherInfo {
    return WeatherInfo(
        id = "${city}_${this.datetime}",
        city = city,
        datetime = this.datetime,
        temp = this.temp,
    )
}