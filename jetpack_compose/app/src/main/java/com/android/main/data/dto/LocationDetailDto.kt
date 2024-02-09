package com.android.main.data.dto

import com.android.main.entity.Location
import com.android.main.entity.LocationDetail
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class LocationDetailDto(
    override val name: String,
    override val id: Long,
    override val type: String,
    override val dimension: String
) : LocationDetail
