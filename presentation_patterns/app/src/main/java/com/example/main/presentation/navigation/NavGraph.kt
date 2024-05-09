package com.example.main.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.main.presentation.SavedWeatherDetailScreen
import com.example.main.presentation.SavedWeatherScreen
import com.example.main.presentation.SearchWeatherScreen
import com.example.main.presentation.WeatherDetailScreen
import com.example.main.view.WeatherDetailViewModel


const val CITY_NAME_KEY = "city"

object MainDestinations {
    const val CITIES_ROUTE = "city"
    const val CITY_DETAIL_ROUTE = "city/{$CITY_NAME_KEY}"
    const val SAVED_CITIES_ROUTE = "saved"
    const val SAVED_CITY_DETAIL_ROUTE = "saved/{$CITY_NAME_KEY}"
}

@Composable
fun NavGraph(viewModel: WeatherDetailViewModel?, navController: NavHostController, modifier: Modifier, startDestination: String = MainDestinations.CITIES_ROUTE) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(MainDestinations.CITIES_ROUTE) {
            SearchWeatherScreen(viewModel, navController)
        }
//        composable(MainDestinations.CITY_DETAIL_ROUTE) {
//            WeatherDetailScreen(viewModel, it.arguments?.getString(CITY_NAME_KEY))
//        }
//        composable(MainDestinations.SAVED_CITIES_ROUTE) {
//            SavedWeatherScreen(viewModel, navController)
//        }
//        composable(MainDestinations.SAVED_CITY_DETAIL_ROUTE) {
//            SavedWeatherDetailScreen(viewModel, it.arguments?.getString(CITY_NAME_KEY))
//        }
    }
}