package com.example.main.worker

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.main.data.WeatherSavedRepository

class SaveWeatherWorker(
    context: Context,
    workerParameters: WorkerParameters,
    val savedRepository: WeatherSavedRepository
): CoroutineWorker(context, workerParameters) {
    override suspend fun doWork(): Result {
        Log.i("Work", "run run run")

        val weather = savedRepository.getWeatherByCity("Moscow")
        Log.i("Work", weather.toString())

        return Result.success()
    }
}