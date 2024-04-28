package com.example.main.presentation.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.main.R

sealed class Screen(val route: String, @StringRes val resourceId: Int, @DrawableRes val iconId: Int) {
    data object Weather : Screen(MainDestinations.CITIES_ROUTE, R.string.menu_weather, R.drawable.weather_icon)
    data object CityList : Screen(MainDestinations.SAVED_CITIES_ROUTE, R.string.menu_cities, R.drawable.cities_icon)
}