package com.test.weatherapp.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.test.weatherapp.domain.util.getGmtOffsetFromSeconds

@Composable
fun WeatherLocationCard(city: String?, state: WeatherState) {
    val info = state.weatherInfo ?: return
    Column {
        Text(
            text = city ?: "Current location",
            style = MaterialTheme.typography.h4.copy(fontWeight = FontWeight.Bold),
            color = Color.White
        )
        Text(
            text = listOfNotNull(info.timeZone, info.offset?.let(::getGmtOffsetFromSeconds))
                .joinToString(" "),
            style = MaterialTheme.typography.subtitle1,
            color = Color.White.copy(alpha = 0.8f)
        )
    }
}
