package com.example.main

import android.app.Application
//import com.example.main.di.DaggerComponent
//import com.example.main.di.DaggerDaggerComponent
//import com.example.main.di.WeatherDaggerModule
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application() {
    override fun onCreate() {
        super.onCreate()

//        component = DaggerDaggerComponent.builder().weatherModule(WeatherDaggerModule(applicationContext)).build()
    }

//    companion object {
//        lateinit var component: DaggerComponent
//    }

}