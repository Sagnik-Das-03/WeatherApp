package com.test.weatherapp.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.weatherapp.domain.location.LocationTracker
import com.test.weatherapp.domain.repository.WeatherRepository
import com.test.weatherapp.domain.util.Resource
import com.test.weatherapp.domain.weather.City
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository,
    private val locationTracker: LocationTracker
): ViewModel() {

    var state by mutableStateOf(WeatherState())
        private set
    var weekstate by mutableStateOf(WeatherWeeklyState())
        private set
    var lat by mutableStateOf(0.0)
        private set
    var lng by mutableStateOf(0.0)
        private set
    var selectedCity by mutableStateOf<City?>(null)
        private set
    var search by mutableStateOf(CitySearchState())
        private set

    private var searchJob: Job? = null
    private var weatherJob: Job? = null
    private var weekJob: Job? = null

    fun searchCities(query: String) {
        searchJob?.cancel()
        search = CitySearchState(query = query)
        if (query.trim().length < 2) return
        searchJob = viewModelScope.launch {
            // Wait for a pause in typing
            delay(300)
            search = when (val result = repository.searchCities(query.trim())) {
                is Resource.Success -> {
                    val cities = result.data.orEmpty()
                    search.copy(cities = cities, message = if (cities.isEmpty()) "No city found" else null)
                }
                is Resource.Error -> search.copy(message = "Couldn't search. Check your connection.")
            }
        }
    }

    /** Shows the weather of [city], or of the phone's location when it is null */
    fun showCity(city: City?) {
        searchJob?.cancel()
        search = CitySearchState()
        selectedCity = city
        loadWeatherInfo()
        loadWeekWeatherInfo()
    }

    private suspend fun coordinates(): Pair<Double, Double>? =
        selectedCity?.let { it.latitude to it.longitude }
            ?: locationTracker.getCurrentLocation()?.let { it.latitude to it.longitude }

    fun loadWeatherInfo() {
        weatherJob?.cancel()
        weatherJob = viewModelScope.launch {
            state = state.copy(
                isLoading = true,
                error = null
            )
            coordinates()?.let { (latitude, longitude) ->
                lat = latitude
                lng = longitude
                when(val result = repository.getWeatherData(latitude, longitude)) {
                    is Resource.Success -> {
                        state = state.copy(
                            weatherInfo = result.data,
                            isLoading = false,
                            error = null
                        )
                    }
                    is Resource.Error -> {
                        state = state.copy(
                            weatherInfo = null,
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            } ?: kotlin.run {
                state = state.copy(
                    isLoading = false,
                    error = "Couldn't retrieve location. Make sure to grant permission and enable GPS."
                )
            }
        }
    }

    fun loadWeekWeatherInfo() {
        weekJob?.cancel()
        weekJob = viewModelScope.launch {
            weekstate = weekstate.copy(
                isLoading = true,
                error = null
            )
            coordinates()?.let { (latitude, longitude) ->
                when(val result = repository.getWeeklyWeatherData(latitude, longitude)) {
                    is Resource.Success -> {
                        weekstate = weekstate.copy(
                            weatherWeeklyInfo = result.data,
                            isLoading = false,
                            error = null
                        )
                    }
                    is Resource.Error -> {
                        weekstate = weekstate.copy(
                            weatherWeeklyInfo = null,
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            } ?: kotlin.run {
                weekstate = weekstate.copy(
                    isLoading = false,
                    error = "Couldn't retrieve location. Make sure to grant permission and enable GPS."
                )
            }
        }
    }

}