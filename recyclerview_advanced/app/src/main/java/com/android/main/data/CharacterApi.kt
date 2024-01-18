package com.android.main.data

import com.android.main.data.dto.ResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface CharacterApi {

    @GET("/character/")
    suspend fun getList(@Query("page") page: Int): ResponseDto
}