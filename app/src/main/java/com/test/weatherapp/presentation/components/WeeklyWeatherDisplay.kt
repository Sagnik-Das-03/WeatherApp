package com.test.weatherapp.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.test.weatherapp.domain.weather.WeatherWeeklyData
import java.time.format.DateTimeFormatter

@Composable
fun WeeklyWeatherDisplay(
    weatherWeeklyData: WeatherWeeklyData,
    modifier: Modifier = Modifier
) {
    val day = remember(weatherWeeklyData) {
        weatherWeeklyData.time.format(DateTimeFormatter.ofPattern("EEE, d MMM"))
    }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = day,
            color = Color.White,
            style = MaterialTheme.typography.body1,
            modifier = Modifier.weight(1f)
        )
        Image(
            painter = painterResource(id = weatherWeeklyData.weatherType.iconRes),
            contentDescription = weatherWeeklyData.weatherType.weatherDesc,
            modifier = Modifier.size(32.dp)
        )
        Text(
            text = "${weatherWeeklyData.apparent_temperature_max}°",
            color = Color.White,
            style = MaterialTheme.typography.body1.copy(fontWeight = FontWeight.Bold),
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.6f)
        )
        Text(
            text = "${weatherWeeklyData.apparent_temperature_min}°",
            color = Color.White.copy(alpha = 0.7f),
            style = MaterialTheme.typography.body1,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.6f)
        )
    }
}
