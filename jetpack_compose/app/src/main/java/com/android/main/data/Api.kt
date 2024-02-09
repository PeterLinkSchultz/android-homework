package com.android.main.data

import com.android.main.data.dto.CharacterDto
import com.android.main.data.dto.EpisodeDto
import com.android.main.data.dto.LocationDetailDto
import com.android.main.data.dto.LocationDto
import com.android.main.data.dto.ResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface Api {

    @GET("character/")
    suspend fun getCharacterList(@Query("page") page: Int): ResponseDto<CharacterDto>

    @GET("location/")
    suspend fun getLocationList(@Query("page") page: Int): ResponseDto<LocationDetailDto>

    @GET("episode/{id}")
    suspend fun getEpisode(@Path("id") id: Int): EpisodeDto
}