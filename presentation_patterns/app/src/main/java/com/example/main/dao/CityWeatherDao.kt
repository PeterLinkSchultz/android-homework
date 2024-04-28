package com.example.main.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.main.entity.room.WeatherInfo

@Dao
interface CityWeatherDao {
    @Insert
    suspend fun create(weather: WeatherInfo)

    @Query("SELECT * FROM WEATHER WHERE id = :id")
    suspend fun getWeatherById(id: String): WeatherInfo?

    @Query("SELECT * FROM WEATHER WHERE city = :city")
    suspend fun getWeatherByCity(city: String): List<WeatherInfo>

    @Update
    suspend fun updateWeather(weather: WeatherInfo)

    @Query("SELECT city FROM weather GROUP BY city")
    suspend fun getCities(): List<String>
}