package com.example.main.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.example.main.entity.room.WeatherInfo
import com.example.main.view.WeatherDetailViewModel
import kotlinx.coroutines.launch

@Composable
fun SavedWeatherDetailScreen(viewModel: WeatherDetailViewModel, city: String?) {
    val coroutineScope = rememberCoroutineScope()
    val weather = remember { mutableStateOf<List<WeatherInfo>>(listOf()) }

    LaunchedEffect(key1 = "city") {
        coroutineScope.launch {
            weather.value = viewModel.getSavedCityDetail(city as String)
        }
    }

    Data(weather.value)
}