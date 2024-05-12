package com.example.main.data

import android.util.Log
import com.example.main.data.dto.WeatherApiResponseDto
import javax.inject.Inject

class WeatherApiRepository {

    suspend fun getWeatherByCity(city: String): WeatherApiResponseDto? {
        kotlin.runCatching {
            Network.api.getWeatherByCity(city, "2023-10-01", "2023-10-07")
        }.fold(
            onSuccess = {
                Log.i("Weather request", it.toString())
                return it
            },
            onFailure = {
                return null
            }
        )
    }
}