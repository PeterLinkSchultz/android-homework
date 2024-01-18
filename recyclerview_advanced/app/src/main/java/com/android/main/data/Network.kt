package com.android.main.data

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create

object Network {
    private const val URL = "https://kinopoiskapiunofficial.tech/api/"

    private val okHttpClient = OkHttpClient.Builder()
        .addNetworkInterceptor(LogInterceptor()).build()

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(MoshiConverterFactory.create())
        .baseUrl(URL)
        .client(okHttpClient)
        .build()

    val api: CharacterApi
        get() = retrofit.create()
}