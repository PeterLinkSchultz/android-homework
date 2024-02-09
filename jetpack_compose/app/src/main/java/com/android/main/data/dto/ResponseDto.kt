package com.android.main.data.dto

import com.android.main.entity.Response
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ResponseDto<T>(
    override val info: ResponseInfoDto,
    override val results: List<T>
): Response<T>

