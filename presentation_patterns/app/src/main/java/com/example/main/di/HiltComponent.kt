package com.example.main.di

import android.content.Context
import com.example.main.data.LastSearchedRepository
import com.example.main.data.WeatherApiRepository
import com.example.main.data.WeatherSavedRepository
import com.example.main.db.AppDB
import com.example.main.domain.WeatherDetailUseCase
import com.example.main.view.WeatherDetailViewModelHilt
import com.example.main.view.WeatherViewModelFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.android.qualifiers.ApplicationContext

import javax.inject.Singleton

@Module
@InstallIn(ActivityComponent::class)
object DetailViewModuleDI {

    @Singleton
    @Provides
    fun appDB(@ApplicationContext context: Context): AppDB  {
        return AppDB.getAppDatabaseInstance(context)
    }

    @Provides
    fun weatherApiRepository(): WeatherApiRepository {
        return WeatherApiRepository()
    }

    @Provides
    fun weatherSavedRepo(db: AppDB): WeatherSavedRepository {
        return WeatherSavedRepository(weatherDao = db.cityWeatherDao())
    }

    @Provides
    fun weatherDetailUseCase(weatherSavedRepo: WeatherSavedRepository):
            WeatherDetailUseCase = WeatherDetailUseCase(weatherApiRepository(), weatherSavedRepo)

    @Provides
    fun lastSearchedRepo(@ApplicationContext context: Context): LastSearchedRepository {
         return LastSearchedRepository(context = context)
    }

    @Provides
    fun viewModel(weatherDetailUseCase: WeatherDetailUseCase, lastSearchedRepo: LastSearchedRepository): WeatherDetailViewModelHilt {
        return WeatherDetailViewModelHilt(weatherDetailUseCase, lastSearchedRepo)
    }

    @Provides
    fun viewModelFactory(weatherDetailUseCase: WeatherDetailUseCase, lastSearchedRepo: LastSearchedRepository): WeatherViewModelFactory {
        return WeatherViewModelFactory(weatherDetailUseCase, lastSearchedRepo)
    }
}
