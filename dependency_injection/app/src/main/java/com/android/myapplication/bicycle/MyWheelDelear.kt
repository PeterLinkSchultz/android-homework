package com.android.myapplication.bicycle

import java.util.UUID

class MyWheelDealer: WheelDealer {
    override fun getWheel(): Wheel {
        val code = UUID.randomUUID()

        return Wheel(code.toString())
    }
}