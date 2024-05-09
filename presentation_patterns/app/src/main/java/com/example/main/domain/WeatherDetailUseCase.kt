package com.example.main.domain

import com.example.main.data.WeatherApiRepository
import com.example.main.data.WeatherSavedRepository
import com.example.main.data.dto.WeatherDetailDto
import com.example.main.data.dto.toWeatherInfo
import com.example.main.entity.WeatherDetail
import com.example.main.entity.room.WeatherInfo
import javax.inject.Inject

class WeatherDetailUseCase @Inject constructor(
    private val weatherApiRepository: WeatherApiRepository,
    private val weatherSavedRepository: WeatherSavedRepository
) {
    suspend fun getWeatherByCity(city: String): List<WeatherDetail> {
        val weather = weatherApiRepository.getWeatherByCity(city)
        if (weather != null) {
            saveToDB(city, weather.days)

            return weather.days
        }

        return weatherSavedRepository.getWeatherByCity(city)
    }

    private suspend fun saveToDB(city: String, daysWeather: List<WeatherDetailDto>) {
        daysWeather.forEach {
            val weatherInfo = it.toWeatherInfo(city)
            val savedData = weatherSavedRepository.getWeatherById(weatherInfo.id)

            if (savedData == null) {
                weatherSavedRepository.save(weatherInfo)
            } else {
                weatherSavedRepository.update(weatherInfo)
            }
        }
    }

    suspend fun getCities(): List<String> {
        return weatherSavedRepository.getCities()
    }

    suspend fun getSavedWeatherByCity(city: String): List<WeatherInfo> {
        return weatherSavedRepository.getWeatherByCity(city)
    }
}