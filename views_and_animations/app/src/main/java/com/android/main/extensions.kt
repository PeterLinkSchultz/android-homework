package com.android.main

fun Long.formatString(): String {
    return if (this > 9) {
        this.toString()
    } else {
        "0$this"
    }
}