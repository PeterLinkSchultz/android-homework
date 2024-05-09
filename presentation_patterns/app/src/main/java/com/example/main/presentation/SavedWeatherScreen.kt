package com.example.main.presentation

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.main.presentation.navigation.MainDestinations
import com.example.main.view.WeatherDetailViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@Composable
fun SavedWeatherScreen(v: WeatherDetailViewModel, navController: NavController) {
    val coroutineScope = rememberCoroutineScope()
    val cities = remember { mutableStateOf<List<String>?>(null) }
    val viewModel: WeatherDetailViewModel = viewModel()

    LaunchedEffect(key1 = "cities") {
        coroutineScope.launch {
            cities.value = viewModel.getSavedCities()
        }
    }

    Column {
        cities.value?.forEach {
            Surface(onClick = {
                navController.navigate("${MainDestinations.SAVED_CITIES_ROUTE}/$it")
            }){
                Text(text = it,
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth())
            }
        }
    }

}