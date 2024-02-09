package com.android.main.data.dto

import com.android.main.entity.Episode
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class EpisodeDto(
    override val id: String,
    override val name: String,
    override val air_date: String,
    override val episode: String,
    override val created: String
) : Episode
