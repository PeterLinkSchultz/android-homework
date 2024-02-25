package com.android.myapplication.bicycle

import java.util.UUID

class MyFrameFactory: FrameFactory {
    override fun getFrame(serialNumber: String, color: Long): Frame {
        return Frame(serialNumber, color)
    }
    override fun getSerial(): String {
        return UUID.randomUUID().toString()
    }
}