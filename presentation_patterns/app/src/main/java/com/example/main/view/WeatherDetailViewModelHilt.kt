package com.example.main.view

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.WorkManager
import com.example.main.data.LastSearchedRepository
import com.example.main.data.WeatherSavedRepository
import com.example.main.domain.WeatherDetailUseCase
import com.example.main.entity.WeatherDetail
import com.example.main.entity.room.WeatherInfo
import com.example.main.presentation.LoadDataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

//@HiltViewModel
class WeatherDetailViewModelHilt (
    private val weatherDetailUseCase: WeatherDetailUseCase,
    private val lastSearchedRepository: LastSearchedRepository,
): ViewModel() {

    private val liveData = MutableLiveData<LoadDataState<List<WeatherDetail>>>()
    val data: LiveData<LoadDataState<List<WeatherDetail>>>
        get() = liveData

    fun searchWeather(city: String) {
        viewModelScope.launch {
            liveData.value = LoadDataState.Loading()
            val weather = weatherDetailUseCase.getWeatherByCity(city)

            if (weather.isEmpty()) {
                liveData.value = LoadDataState.Empty()
            } else {
                liveData.value = LoadDataState.Success(weather)
            }
        }
    }

    suspend fun getSavedCities(): List<String> {
        return weatherDetailUseCase.getCities()
    }

    suspend fun getSavedCityDetail(city: String): List<WeatherInfo> {
        return weatherDetailUseCase.getSavedWeatherByCity(city)
    }

    fun getLastSearchedCity(): String {
        return lastSearchedRepository.getLastCity()
    }

    fun saveLastSearched(city: String) {
        lastSearchedRepository.saveLast(city)
    }
}