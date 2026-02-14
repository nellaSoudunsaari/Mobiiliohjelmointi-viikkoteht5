package com.example.kotlinperusteet_vko5.viewModel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlinperusteet_vko5.BuildConfig
import com.example.kotlinperusteet_vko5.data.model.WeatherResponse
import com.example.kotlinperusteet_vko5.data.remote.RetrofitInstance
import kotlinx.coroutines.launch


data class WeatherUiState(
    val city: String = "",
    val weather: WeatherResponse? = null,
    val isLoading: Boolean = false,
    var errorMsg: String? = null
)

class WeatherViewModel : ViewModel() {
    var uiState by mutableStateOf(WeatherUiState())
        private set

    fun updateCity(newCity: String) {
        uiState = uiState.copy(city = newCity)
    }

    fun fetchWeather() {
        viewModelScope.launch{
            uiState = uiState.copy(isLoading = true, errorMsg = null)
            try{
                val res = RetrofitInstance.api.getWeatherByCity(
                    city = uiState.city,
                    apiKey = BuildConfig.OPENWEATHER_API_KEY
                )

                uiState = uiState.copy(
                    weather = res,
                    isLoading = false
                )
            } catch (e: Exception) {
                Log.e("WeatherViewModel", "Error while fetching weather: ", e)
                uiState = uiState.copy(
                    isLoading = false,
                    errorMsg = "Error while fetching weather :/"
                )
            }
        }
    }
}