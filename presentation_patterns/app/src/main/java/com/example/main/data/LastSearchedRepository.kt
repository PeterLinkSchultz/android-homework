package com.example.main.data

import android.content.Context
import android.content.SharedPreferences
import javax.inject.Inject

class LastSearchedRepository @Inject constructor(private val context: Context) {

    fun getLastCity(): String {
        val sharedPreferences = context.getSharedPreferences(LAST_SAVED, Context.MODE_PRIVATE)

        return sharedPreferences.getString(LAST_CITY, "") ?: ""
    }

    fun saveLast(city: String) {
        val sharedPreferences = context.getSharedPreferences(LAST_SAVED, Context.MODE_PRIVATE)

        with(sharedPreferences.edit()) {
            putString(LAST_CITY, city)
            apply()
        }
    }


    companion object {
        const val LAST_SAVED = "last_saved"
        const val LAST_CITY = "last_city"
    }
}