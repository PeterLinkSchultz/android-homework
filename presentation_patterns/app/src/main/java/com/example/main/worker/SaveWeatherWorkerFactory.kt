package com.example.main.worker

import android.content.Context
import androidx.work.ListenableWorker
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import com.example.main.data.WeatherSavedRepository

class SaveWeatherWorkerFactory(
    private val context: Context,
    private val savedRepository: WeatherSavedRepository): WorkerFactory() {

    override fun createWorker(
        appContext: Context,
        workerClassName: String,
        workerParameters: WorkerParameters
    ): ListenableWorker? {
        return when (workerClassName) {
            SaveWeatherWorker::class.java.name -> SaveWeatherWorker(
                context = appContext,
                workerParameters = workerParameters,
                savedRepository = savedRepository,
            )
            else -> null
        }
    }
}