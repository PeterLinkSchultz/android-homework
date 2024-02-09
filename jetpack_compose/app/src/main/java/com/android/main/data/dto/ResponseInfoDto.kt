package com.android.main.data.dto

import com.android.main.entity.ResponseInfo
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ResponseInfoDto(
    override val count: Int,
    override val pages: Int,
    override val next: String?
): ResponseInfo