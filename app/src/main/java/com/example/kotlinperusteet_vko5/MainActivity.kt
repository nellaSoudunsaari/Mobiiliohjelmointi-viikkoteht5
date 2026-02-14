package com.example.kotlinperusteet_vko5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.kotlinperusteet_vko5.ui.WeatherScreen
import com.example.kotlinperusteet_vko5.ui.theme.Kotlinperusteet_vko5Theme
import com.example.kotlinperusteet_vko5.viewModel.WeatherViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Kotlinperusteet_vko5Theme {
                    WeatherScreen(taskViewModel = WeatherViewModel())
                }
            }
        }
    }
