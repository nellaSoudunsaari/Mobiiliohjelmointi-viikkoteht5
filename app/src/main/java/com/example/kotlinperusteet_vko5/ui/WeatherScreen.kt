package com.example.kotlinperusteet_vko5.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.kotlinperusteet_vko5.viewModel.WeatherViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(taskViewModel: WeatherViewModel){
    val state = taskViewModel.uiState

    Scaffold(
        containerColor = Color(red = 47, green = 70, blue = 110),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color( red = 11, green = 47, blue = 110)
                ),
                title = { Text("Weather", color = Color.White)}
            )
        }
    ){ paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            OutlinedTextField(
                value = state.city,
                onValueChange = {taskViewModel.updateCity(it)},
                label = { Text("City") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { taskViewModel.fetchWeather() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Get weather")
            }

            when{
                state.isLoading -> CircularProgressIndicator()
                state.errorMsg != null -> Text(text = state.errorMsg!!, color = Color.White)
                state.weather != null ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(red = 77, green = 108, blue = 161)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(12.dp)
                                .align(Alignment.CenterHorizontally)
                        ) {
                            val icon = state.weather.weather.firstOrNull()?.icon
                            AsyncImage(
                                model = "https://openweathermap.org/img/wn/${icon}@2x.png",
                                contentDescription = state.weather.weather.firstOrNull()!!.description,
                                modifier = Modifier.size(80.dp)
                            )

                            Text(
                                text = state.weather.name,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Temperature: ${state.weather.main.temp}°C",
                                color = Color.White
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Wind: ${state.weather.wind.speed.toInt()} m/s",
                                color = Color.White
                            )

                        }
                    }
                }
        }


    }
}