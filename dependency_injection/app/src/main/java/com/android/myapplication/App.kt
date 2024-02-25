package com.android.myapplication

import android.app.Application
import com.android.myapplication.bicycle.Bicycle
import com.android.myapplication.bicycle.BicycleFactory
import com.android.myapplication.bicycle.FrameFactory
import com.android.myapplication.bicycle.KoinBicycleFactory
import com.android.myapplication.bicycle.MyFrameFactory
import com.android.myapplication.bicycle.MyWheelDealer
import com.android.myapplication.bicycle.WheelDealer
import com.android.myapplication.dagger.DaggerComponent
import com.android.myapplication.dagger.DaggerDaggerComponent
import org.koin.core.context.startKoin
import org.koin.dsl.module

class App: Application() {
    companion object {
        lateinit var component: DaggerComponent
    }

    override fun onCreate() {
        super.onCreate()

        component = DaggerDaggerComponent.builder().build()

        startKoin {
            modules(
                module {
                    single { MyWheelDealer() }
                    single { MyFrameFactory() }
                    factory<KoinBicycleFactory> { KoinBicycleFactory(get(), get()) }
                }
            )
        }
    }
}