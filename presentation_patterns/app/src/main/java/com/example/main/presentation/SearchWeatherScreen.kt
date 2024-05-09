package com.example.main.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.main.R
import com.example.main.presentation.navigation.MainDestinations.CITIES_ROUTE
import com.example.main.view.WeatherDetailViewModel

@Composable
fun SearchWeatherScreen(view: WeatherDetailViewModel?, navController: NavController) {
    val viewModel: WeatherDetailViewModel = viewModel()
    var text by remember { mutableStateOf(TextFieldValue(viewModel.getLastSearchedCity())) }

    Row(modifier = Modifier.padding(8.dp)) {
        Column {
            OutlinedTextField(
                value = text,
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.search_icon),
                        contentDescription = ""
                    )
                },
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                onValueChange = { newValue -> text = newValue }
            )
            SearchResult(search = text.text) {
                viewModel.saveLastSearched(it)
                navController.navigate("$CITIES_ROUTE/$it")
            }
        }
    }
}
val cities = listOf(
    "Moscow",
    "Tbilisi",
    "Barcelona",
    "Berlin",
    "Munich",
    "Madrid",
    "New-York",
)

@Composable
fun SearchResult(search: String, onClick: (city: String) -> Unit) {
    val result = cities.filter {
        it.lowercase().contains(search.lowercase())
    }
    Column {
        result.forEach {
            Surface(onClick = {
                onClick(it)
            }){
                Text(text = it,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth())
            }
        }
    }
}