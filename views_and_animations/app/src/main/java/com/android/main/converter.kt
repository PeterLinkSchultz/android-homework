package com.android.main

fun getHours(time: Long) = time / (60 * 60)
fun getMinutes(time: Long) = (time % (60 * 60) )/ 60
fun getSeconds(time: Long) = time % 60