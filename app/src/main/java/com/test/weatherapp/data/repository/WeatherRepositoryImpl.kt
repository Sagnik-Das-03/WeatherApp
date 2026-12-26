package com.test.weatherapp.data.repository

import com.test.weatherapp.data.mappers.toWeatherInfo
import com.test.weatherapp.data.mappers.toWeatherWeekInfo
import com.test.weatherapp.data.remote.GeocodingApi
import com.test.weatherapp.data.remote.WeatherApi
import com.test.weatherapp.domain.repository.WeatherRepository
import com.test.weatherapp.domain.util.Resource
import com.test.weatherapp.domain.weather.City
import com.test.weatherapp.domain.weather.WeatherInfo
import com.test.weatherapp.domain.weather.WeatherWeeklyInfo
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi,
    private val geocodingApi: GeocodingApi
): WeatherRepository {

    override suspend fun getWeatherData(lat: Double, long: Double): Resource<WeatherInfo> {
        return try {
            Resource.Success(
                data = api.getWeatherData(
                    lat = lat,
                    long = long,

                ).toWeatherInfo()
            )
        } catch (e: CancellationException) {
            throw e
        } catch(e: Exception) {
            e.printStackTrace()
            Resource.Error(e.message ?: "An unknown error occurred.")
        }
    }

    override suspend fun getWeeklyWeatherData(
        lat: Double,
        long: Double
    ): Resource<WeatherWeeklyInfo> {
        return try{
            Resource.Success(
                data = api.getWeatherData(
                    lat = lat,
                    long = long
                ).toWeatherWeekInfo()
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e:Exception) {
            e.printStackTrace()
            Resource.Error(e.message ?: "An unknown error occured")
        }

    }

    override suspend fun searchCities(name: String): Resource<List<City>> {
        return try {
            Resource.Success(
                data = geocodingApi.searchCities(name).results.orEmpty().map { city ->
                    City(
                        name = city.name,
                        region = listOfNotNull(city.region, city.country).distinct().joinToString(", "),
                        latitude = city.latitude,
                        longitude = city.longitude
                    )
                }
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            e.printStackTrace()
            Resource.Error(e.message ?: "An unknown error occurred.")
        }
    }
}
