package com.android.myapplication.dagger

import com.android.myapplication.bicycle.Bicycle
import com.android.myapplication.bicycle.BicycleFactory
import com.android.myapplication.bicycle.Frame
import com.android.myapplication.bicycle.FrameFactory
import com.android.myapplication.bicycle.MyWheelDealer
import com.android.myapplication.bicycle.WheelDealer
import dagger.Component
import dagger.Module
import dagger.Provides
import java.util.UUID
import javax.inject.Named
import javax.inject.Singleton


@Singleton
@Component(
    modules = [BicycleDaggerModule::class]
)
interface DaggerComponent {
    fun bicycleFactory(): BicycleFactory
}

@Module
class BicycleDaggerModule {
    @Provides
    @Singleton
    @Named("wheelDealer")
    fun wheelDealer(): WheelDealer = MyWheelDealer()

    @Provides
    @Named("frameFactory")
    fun frameFactory(): FrameFactory = object : FrameFactory {
        override fun getFrame(serialNumber: String, color: Long): Frame {
            return Frame(serialNumber, color)
        }
        override fun getSerial(): String {
            return UUID.randomUUID().toString()
        }
    }

    @Provides
    fun bicycleFactory(@Named("wheelDealer") wheelDealer: WheelDealer, @Named("frameFactory") frameFactory: FrameFactory): BicycleFactory = object : BicycleFactory {
        override fun build(logo: String, color: Long): Bicycle {
            val wheels = listOf(wheelDealer.getWheel(), wheelDealer.getWheel())
            val frame = frameFactory.getFrame(frameFactory.getSerial(), color)

            return Bicycle(logo, frame, wheels)
        }
    }
}