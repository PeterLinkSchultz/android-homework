package com.example.main.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.main.data.LastSearchedRepository
import com.example.main.domain.WeatherDetailUseCase
import javax.inject.Inject

class WeatherViewModelFactory @Inject constructor(
    private val weatherDetailUseCase: WeatherDetailUseCase,
    private val lastSearchedRepository: LastSearchedRepository,
): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return WeatherDetailViewModelHilt(weatherDetailUseCase, lastSearchedRepository) as T
    }
}