package com.android.main.data.dto

import com.android.main.entity.Location
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class LocationDto(
    override val name: String,
) : Location
