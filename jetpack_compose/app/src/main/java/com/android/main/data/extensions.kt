package com.android.main.data

fun String.getEpisodeId(): Int {
    return this.substringAfter("episode/").toInt()
}