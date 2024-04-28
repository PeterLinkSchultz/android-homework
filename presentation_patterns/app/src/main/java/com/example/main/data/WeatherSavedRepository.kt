package com.example.main.data

import android.util.Log
import com.example.main.dao.CityWeatherDao
import com.example.main.data.dto.WeatherDetailDto
import com.example.main.entity.room.WeatherInfo

class WeatherSavedRepository(private val weatherDao: CityWeatherDao) {

    suspend fun getWeatherByCity(city: String): List<WeatherInfo> {
        return weatherDao.getWeatherByCity(city)
    }

    suspend fun save(weather: WeatherInfo) {
        weatherDao.create(weather)
    }

    suspend fun getWeatherById(id: String): WeatherInfo? {
        return weatherDao.getWeatherById(id)
    }

    suspend fun update(weather: WeatherInfo) {
        return weatherDao.updateWeather(weather)
    }

    suspend fun getCities(): List<String> {
        return weatherDao.getCities()
    }
}