package com.test.weatherapp.data.remote

import com.squareup.moshi.Json
import retrofit2.http.GET
import retrofit2.http.Query

interface GeocodingApi {

    @GET("v1/search?count=5")
    suspend fun searchCities(@Query("name") name: String): CitySearchDto
}

data class CitySearchDto(
    // Left out of the response when nothing matches
    @field:Json(name = "results")
    val results: List<CityDto>?
)

data class CityDto(
    @field:Json(name = "name")
    val name: String,
    @field:Json(name = "admin1")
    val region: String?,
    @field:Json(name = "country")
    val country: String?,
    @field:Json(name = "latitude")
    val latitude: Double,
    @field:Json(name = "longitude")
    val longitude: Double
)
