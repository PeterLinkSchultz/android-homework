package com.android.main

import android.content.Context
import android.location.Location
import android.os.Build
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkRequest
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import org.shredzone.commons.suncalc.SunTimes
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime

class CalculateTimeWorker(private val context: Context, workerParameters: WorkerParameters):
    CoroutineWorker(context, workerParameters) {

    override suspend fun doWork(): Result {
        val location = LocationProvider(context).getLocation()
        val timeShifting = inputData.getLong(INPUT_KEY, 0L)
        val result = calculateTime(timeShifting, location)
        val outputData = workDataOf(TIME_KEY to result)

        return Result.success(outputData)
    }

    private fun calculateTime(timeShifting: Long, location: Location?): Long {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val dateTime = ZonedDateTime.now()
            val time = SunTimes.compute()
                .on(dateTime)
                .at(location?.latitude ?: 0.0, location?.longitude ?: 0.0)
                .execute()

            if (time.rise == null) {
                return 0
            }

            val rise = time.rise!!

            return rise.plusSeconds(timeShifting).toEpochSecond().times(1000L)
        } else {
            return 0
        }
    }

    companion object {
        const val TIME_KEY = "resulted_time"
        const val INPUT_KEY = "input_time"
        private const val TAG = "CalculateTime"

        fun createWorkRequest(inputData: Long): OneTimeWorkRequest {
            return OneTimeWorkRequestBuilder<CalculateTimeWorker>()
                .addTag(TAG)
                .setInputData(workDataOf(INPUT_KEY to inputData))
                .build()
        }
    }
}