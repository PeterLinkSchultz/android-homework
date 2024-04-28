package com.example.main.data

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create

object Network {
    const val API_TOKEN = "5YWDNMPK4TQBRLDAVSSUNNLRG"
    private const val URL = "https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/"

    private val okHttpClient = OkHttpClient
        .Builder()
        .addInterceptor(AuthTokenInterceptor())
        .build()

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(MoshiConverterFactory.create())
        .baseUrl(URL)
        .client(okHttpClient)
        .build()

    val api: WeatherApi
        get() = retrofit.create()
}
