package com.android.main.data.dto

import com.android.main.entity.Character
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CharacterDto(
    override val id: Int,
    override val name: String,
    override val type: String,
    override val image: String,
    override val location: LocationDto
) : Character
