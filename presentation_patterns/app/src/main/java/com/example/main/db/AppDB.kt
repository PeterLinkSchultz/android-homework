package com.example.main.db

import android.content.Context
import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.main.dao.CityWeatherDao
import com.example.main.entity.room.WeatherInfo

//
@Database(entities = [
    WeatherInfo::class
], version = 2)
abstract class AppDB: RoomDatabase() {
    abstract fun cityWeatherDao(): CityWeatherDao

    companion object {
        private var dbInstance: AppDB? = null

        fun getAppDatabaseInstance(context: Context): AppDB {
            if (dbInstance == null) {
                dbInstance = Room.databaseBuilder(
                    context,
                    AppDB::class.java,
                    "db"
                ).build()
            }

            return dbInstance!!
        }
    }
}
