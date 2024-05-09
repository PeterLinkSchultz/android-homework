package com.example.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.main.presentation.navigation.BottomMenu
import com.example.main.presentation.navigation.NavGraph
import com.example.main.ui.theme.MainTheme
import com.example.main.view.WeatherDetailViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
//
//    private val viewModel: WeatherDetailViewModel by viewModels {
//        App.component.viewModelFactory()
//    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()

            MainTheme {
                Scaffold(
                    bottomBar = {
                        BottomMenu(navController = navController)
                    }
                ) {
                    NavGraph(null, navController, Modifier.padding(it))
                }
            }
        }
    }
}
