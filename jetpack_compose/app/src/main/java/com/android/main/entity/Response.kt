package com.android.main.entity

interface Response<T> {
    val info: ResponseInfo
    val results: List<T>
}