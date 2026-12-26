package com.test.weatherapp.presentation

import com.test.weatherapp.domain.weather.City

data class CitySearchState(
    val query: String = "",
    val cities: List<City> = emptyList(),
    val message: String? = null
)
