package com.android.main.data.dto

import android.os.Parcelable
import com.android.main.entity.Character
import com.android.main.entity.Status
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.RawValue

@JsonClass(generateAdapter = true)
@Parcelize
data class CharacterDto(
    override val id: Int,
    override val name: String,
    override val species: String,
    override val image: String,
    override val location:
    @RawValue LocationDto,
    override val status: Status,
    override val episode: List<String>,
    override val gender: String
) : Character, Parcelable
