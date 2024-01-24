package com.android.main.data.dto

import com.android.main.entity.Character
import com.android.main.entity.Status
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CharacterDto(
    override val id: Int,
    override val name: String,
    override val species: String,
    override val image: String,
    override val location: LocationDto,
    override val status: Status
) : Character
