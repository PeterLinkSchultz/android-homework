//package com.example.main.di
//
//import android.content.Context
//import android.util.Log
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.ViewModelProvider
//import androidx.work.Configuration
//import androidx.work.WorkManager
//import com.example.main.data.LastSearchedRepository
//import com.example.main.data.WeatherApiRepository
//import com.example.main.data.WeatherSavedRepository
//import com.example.main.db.AppDB
//import com.example.main.domain.WeatherDetailUseCase
//import com.example.main.view.WeatherDetailViewModel
//import com.example.main.worker.SaveWeatherWorkerFactory
//import dagger.Component
//import dagger.Module
//import dagger.Provides
//import dagger.hilt.InstallIn
//import dagger.hilt.components.SingletonComponent
//import javax.inject.Named
//import javax.inject.Singleton
//
//
//@Singleton
//@Component(
//    modules = [WeatherDaggerModule::class]
//)
//interface DaggerComponent {
//    fun viewModelFactory(): ViewModelProvider.Factory
//
//    @Component.Builder
//    interface Builder {
//        fun weatherModule(roomModule: WeatherDaggerModule): Builder
//        fun build(): DaggerComponent
//    }
//
//    companion object {
//        fun create(): DaggerComponent {
//            return DaggerDaggerComponent.builder().build()
//        }
//    }
//}
//
//@Module
//class WeatherDaggerModule(private val context: Context) {
//
//    @Singleton
//    @Provides
//    @Named("appDb")
//    fun appDb(): AppDB = AppDB.getAppDatabaseInstance(context)
//
//    @Provides
//    @Singleton
//    @Named("weatherApiRepo")
//    fun weatherApiRepo() = WeatherApiRepository()
//
//    @Singleton
//    @Provides
//    @Named("weatherSavedRepo")
//    fun weatherSavedRepo(): WeatherSavedRepository = WeatherSavedRepository(weatherDao = appDb().cityWeatherDao())
//
//    @Singleton
//    @Provides
//    @Named("lastSearchedRepo")
//    fun lastSearchedRepo(): LastSearchedRepository = LastSearchedRepository(context = context)
//
//    @Provides
//    @Singleton
//    @Named("weatherDetailUseCase")
//    fun weatherDetailUseCase(
//        @Named("weatherApiRepo") weatherApiRepo: WeatherApiRepository,
//        @Named("weatherSavedRepo") weatherSavedRepo: WeatherSavedRepository,
//    ): WeatherDetailUseCase = WeatherDetailUseCase(weatherApiRepo, weatherSavedRepo)
//
//    @Provides
//    @Named("workManager")
//    fun workManager(): WorkManager {
//        WorkManager.initialize(
//            context,
//            Configuration.Builder()
//                .setWorkerFactory(
//                    SaveWeatherWorkerFactory(context, weatherSavedRepo())
//                )
//                .build()
//        )
//        return WorkManager.getInstance(context)
//    }
//
//    @Provides
//    fun viewModelFactory(@Named("weatherDetailUseCase") weatherDetailUseCase: WeatherDetailUseCase): ViewModelProvider.Factory {
//        return object : ViewModelProvider.Factory {
//            override fun <T : ViewModel> create(modelClass: Class<T>): T {
//                return WeatherDetailViewModel(weatherDetailUseCase, lastSearchedRepo(), workManager()) as T
//            }
//        }
//    }
//}