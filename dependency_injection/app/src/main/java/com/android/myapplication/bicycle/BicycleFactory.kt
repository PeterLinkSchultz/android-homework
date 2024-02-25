package com.android.myapplication.bicycle

interface BicycleFactory {
    fun build(logo: String, color: Long): Bicycle
}