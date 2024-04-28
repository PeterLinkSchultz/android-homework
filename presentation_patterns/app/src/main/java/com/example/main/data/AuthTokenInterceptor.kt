package com.example.main.data

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response

class AuthTokenInterceptor: Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val newUrl = originalRequest.url().newBuilder().addQueryParameter(
            TOKEN_KEY, Network.API_TOKEN
        ).build()
        val request = originalRequest.newBuilder()
            .url(newUrl)
            .build()
        
        return chain.proceed(request)
    }

    companion object {
        const val TOKEN_KEY = "key"
    }
}
