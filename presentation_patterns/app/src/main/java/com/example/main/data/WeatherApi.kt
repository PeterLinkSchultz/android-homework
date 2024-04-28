package com.example.main.data

import com.example.main.data.dto.WeatherApiResponseDto
import retrofit2.http.GET
import retrofit2.http.Path


interface WeatherApi {
    @GET("{city}/{dateFrom}/{dateTo}")
    suspend fun getWeatherByCity(
        @Path("city") city: String,
        @Path("dateFrom") dateFrom: String,
        @Path("dateTo") dateTo: String,
    ): WeatherApiResponseDto
}