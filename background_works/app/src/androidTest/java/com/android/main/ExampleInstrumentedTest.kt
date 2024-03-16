package com.android.main

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*

import android.location.Location
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @Test
    fun useAppContext() {
        // Context of the app under test.
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.android.main", appContext.packageName)
    }

    @Test
    fun testCalculateRisingTimeWithoutShift() {
        val risingTime = CalculateTimeWorker.calculateRisingTimeInSeconds(startDateTime, 0, location)
        val predefinedTime = predefinedDateTime.toEpochSecond().times(1000)

        assertEquals(predefinedTime, risingTime)
    }
    @Test
    fun testCalculateRisingTimeWithShift() {
        val shiftInSec = 2L
        val risingTime = CalculateTimeWorker.calculateRisingTimeInSeconds(startDateTime, shiftInSec, location)
        val predefinedTime = predefinedDateTime.plusSeconds(shiftInSec).toEpochSecond().times(1000)

        assertEquals(predefinedTime, risingTime)
    }

    companion object {
        private val coordinates = arrayOf(41.0, -8.6)
        val location = Location("MockProvider").apply {
            latitude = coordinates[0]
            longitude = coordinates[1]
        }

        val startDateTime = getZoneTimeFrom(
            2024,
            1,
            1,
            0,
            0
        )
        val predefinedDateTime = getZoneTimeFrom(
            2024,
            1,
            1,
            7,
            59,
            14,
        )

        private fun getZoneTimeFrom(year: Int, month: Int, day: Int, hour: Int, minute: Int, second: Int = 0):
                ZonedDateTime
        {
            val zoneId = ZoneId.of("GMT")
            val localDateTime = LocalDateTime.of(
                year,
                month,
                day,
                hour,
                minute,
                second,
            )

            return ZonedDateTime.of(localDateTime, zoneId)
        }

    }
}