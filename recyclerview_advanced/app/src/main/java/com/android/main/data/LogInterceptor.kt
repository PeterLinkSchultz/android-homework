package com.android.main.data

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response

class LogInterceptor: Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        Log.i("Reftofit request", originalRequest.url().encodedPath())

        return chain.proceed(originalRequest)
    }
}