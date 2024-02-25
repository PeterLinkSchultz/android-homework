package com.android.myapplication

import android.os.Bundle
import android.util.Log
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.android.myapplication.bicycle.BicycleFactory
import com.android.myapplication.bicycle.KoinBicycleFactory
import com.android.myapplication.ui.theme.MyApplicationTheme
import org.koin.android.ext.android.get

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row {
                            val context = LocalContext.current

                            Button(onClick = {
                                val bicycle =
                                    App.component.bicycleFactory().build("Dagger", 255255255)

                                Toast(context).apply {
                                    setText(bicycle.print())
                                    show()
                                }
                            }) {
                                Text(text = "Dagger 2")
                            }
                        }
                        Row {
                            val context = LocalContext.current

                            Button(onClick = {
                                val bicycleFactory: KoinBicycleFactory = get()
                                val bicycle = bicycleFactory.build("Koin", 255255255)

                                Toast(context).apply {
                                    setText(bicycle.print())
                                    show()
                                }
                            }) {
                                Text(text = "Koin")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}