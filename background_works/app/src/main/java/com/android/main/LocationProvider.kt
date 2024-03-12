package com.android.main

import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager.PERMISSION_GRANTED
import android.location.Location
import com.google.android.gms.location.LocationServices
import com.google.android.gms.tasks.Task
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

class LocationProvider(private val context: Context) {

    private fun hasPermission(): Boolean {
        return REQUIRED_PERMISSION.any {
                permission -> context.checkSelfPermission(permission) == PERMISSION_GRANTED
        }
    }

    @SuppressLint("MissingPermission")
    suspend fun getLocation(): Location? {
        return if (hasPermission()) {
            suspendCoroutine {continuation ->
                val locationTask = getLocationTask()

                locationTask.addOnSuccessListener { location ->
                    continuation.resume(location)
                }
                locationTask.addOnFailureListener {
                    continuation.resume(null)
                }
            }
        } else {
            null
        }
    }

    @SuppressLint("MissingPermission")
    fun getLocationTask(): Task<Location> {
        return LocationServices.getFusedLocationProviderClient(context).lastLocation
    }

    companion object {
        private val REQUIRED_PERMISSION: Array<String> = arrayOf(
            android.Manifest.permission.ACCESS_FINE_LOCATION,
            android.Manifest.permission.ACCESS_COARSE_LOCATION,
        )
    }

}