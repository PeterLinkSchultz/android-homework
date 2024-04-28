package com.example.main.entity.room

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.main.entity.WeatherDetail

@Entity("weather")
data class WeatherInfo(
    @PrimaryKey
    val id: String,
    @ColumnInfo("city")
    val city: String,
    @ColumnInfo("datetime")
    override val datetime: String,
    @ColumnInfo("temp")
    override val temp: Double
): WeatherDetail