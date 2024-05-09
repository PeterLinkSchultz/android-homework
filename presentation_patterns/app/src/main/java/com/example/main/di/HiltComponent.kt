package com.example.main.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.main.data.LastSearchedRepository
import com.example.main.data.WeatherApiRepository
import com.example.main.data.WeatherSavedRepository
import com.example.main.db.AppDB
import com.example.main.domain.WeatherDetailUseCase
import com.example.main.view.WeatherDetailViewModel
import com.example.main.view.WeatherDetailViewModelHilt
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DetailViewModuleDI {

    @Singleton
    @Provides
    fun appDB(@ApplicationContext context: Context): AppDB  {
        return AppDB.getAppDatabaseInstance(context)
    }

    @Singleton
    @Provides
    fun weatherApiRepository(): WeatherApiRepository {
        return WeatherApiRepository()
    }

    @Singleton
    @Provides
    fun weatherSavedRepo(@ApplicationContext context: Context): WeatherSavedRepository {
        return WeatherSavedRepository(weatherDao = appDB(context).cityWeatherDao())
    }

    @Singleton
    @Provides
    fun weatherDetailUseCase(@ApplicationContext context: Context):
            WeatherDetailUseCase = WeatherDetailUseCase(weatherApiRepository(), weatherSavedRepo(context))

    @Singleton
    @Provides
    fun lastSearchedRepo(@ApplicationContext context: Context): LastSearchedRepository{
         return LastSearchedRepository(context = context)
    }

    @Singleton
    @Provides
    fun viewModel(@ApplicationContext context: Context): WeatherDetailViewModelHilt {
        return WeatherDetailViewModelHilt(weatherDetailUseCase(context), lastSearchedRepo(context))
    }

//    @Singleton
//    @Provides
//    fun viewModelFactory(@ApplicationContext context: Context): ViewModelProvider.Factory {
//        return object : ViewModelProvider.Factory {
//            override fun <T : ViewModel> create(modelClass: Class<T>): T {
//                return WeatherDetailViewModelHilt(weatherDetailUseCase(context), lastSearchedRepo(context)) as T
//            }
//        }
//    }
}
