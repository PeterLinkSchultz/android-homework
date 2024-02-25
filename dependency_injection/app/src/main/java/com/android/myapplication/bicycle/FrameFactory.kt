package com.android.myapplication.bicycle

interface FrameFactory {
    fun getFrame(serialNumber: String, color: Long): Frame
    fun getSerial(): String
}