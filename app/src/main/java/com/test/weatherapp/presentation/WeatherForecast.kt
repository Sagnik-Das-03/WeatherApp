package com.test.weatherapp.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.test.weatherapp.presentation.components.HourlyWeatherDisplay
import java.time.LocalDateTime
import java.time.ZoneOffset

private const val HOURS_SHOWN = 24

@Composable
fun WeatherForecast(
    state: WeatherState,
    modifier: Modifier = Modifier
) {
    val offset = state.weatherInfo?.offset?.toIntOrNull() ?: 0
    val now = LocalDateTime.now(ZoneOffset.ofTotalSeconds(offset))
    val nextHours = state.weatherInfo?.weatherDataPerDay?.values?.flatten()
        ?.filter { it.time.isAfter(now) }
        ?.take(HOURS_SHOWN)
        ?: return
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(color = Color.Black.copy(alpha = 0.2f), shape = RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(
            text = "Next 24 hours",
            color = Color.White,
            style = MaterialTheme.typography.subtitle1.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(nextHours) { weatherData ->
                HourlyWeatherDisplay(weatherData = weatherData)
            }
        }
    }
}
