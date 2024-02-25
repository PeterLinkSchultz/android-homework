package com.android.myapplication.bicycle

class KoinBicycleFactory(private val wheelDealer: MyWheelDealer, private val frameFactory: MyFrameFactory): BicycleFactory {
    override fun build(logo: String, color: Long): Bicycle {
        val wheels = listOf(wheelDealer.getWheel(), wheelDealer.getWheel())
        val frame = frameFactory.getFrame(frameFactory.getSerial(), color)

        return Bicycle(logo, frame, wheels)
    }
}