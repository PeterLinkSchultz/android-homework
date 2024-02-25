package com.android.myapplication.bicycle

class Bicycle(
    private val logo: String,
    private val frame: Frame,
    val wheels: List<Wheel>
) {
    fun print(): String {
        return "Logo: $logo \n" +
                "Frame: ${frame.color} / ${frame.serialNumber} \n" +
                "Wheels: ${wheels[0].serialNumber} \n ${wheels[1].serialNumber}"
    }
}