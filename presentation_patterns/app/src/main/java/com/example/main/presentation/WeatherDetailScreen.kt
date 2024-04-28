package com.example.main.presentation

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewModelScope
import com.example.main.FahrenheitToCelcium
import com.example.main.entity.WeatherDetail
import com.example.main.entity.room.WeatherInfo
import com.example.main.view.WeatherDetailViewModel
import dagger.Component
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun WeatherDetailScreen(viewModel: WeatherDetailViewModel, city: String?) {
    val state by viewModel.data.observeAsState()

    LaunchedEffect(key1 = "search") {
        launch(Dispatchers.IO) {
            if (city != null) viewModel.searchWeather(city)
        }
    }
    Row {
        when (state) {
            is LoadDataState.Loading -> Spinner()
            is LoadDataState.Empty -> EmptyState()
            is LoadDataState.Success -> Data((state as LoadDataState.Success<List<WeatherDetail>>).model)
            null -> EmptyState()
        }
    }
}

@Composable
fun Spinner() {
    Text(text = "Spinner")
}
@Composable
fun EmptyState() {
    Row {
        Text(text = "No data")
    }
}
@Composable
fun Data(items: List<WeatherDetail>) {
    Column {
        items.forEach {
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(text = it.datetime)
                Text(text = it.temp.FahrenheitToCelcium().roundToInt().toString())
            }
        }
    }
}