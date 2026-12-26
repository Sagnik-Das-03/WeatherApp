package com.test.weatherapp.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.test.weatherapp.domain.weather.City

@Composable
fun LocationSearch(
    state: CitySearchState,
    onQueryChange: (String) -> Unit,
    onCityClick: (City) -> Unit,
    onCurrentLocationClick: () -> Unit
) {
    val focusManager = LocalFocusManager.current
    val pickCity = { city: City ->
        focusManager.clearFocus()
        onCityClick(city)
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Color.Black.copy(alpha = 0.2f))
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextField(
                value = state.query,
                onValueChange = onQueryChange,
                placeholder = { Text("Search for a city") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = if (state.query.isEmpty()) null else {
                    {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear")
                        }
                    }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { state.cities.firstOrNull()?.let(pickCity) }),
                colors = TextFieldDefaults.textFieldColors(
                    textColor = Color.White,
                    cursorColor = Color.White,
                    backgroundColor = Color.Transparent,
                    placeholderColor = Color.White.copy(alpha = 0.7f),
                    leadingIconColor = Color.White,
                    trailingIconColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                modifier = Modifier.weight(1f)
            )
            IconButton(
                onClick = {
                    focusManager.clearFocus()
                    onCurrentLocationClick()
                }
            ) {
                Icon(Icons.Default.LocationOn, contentDescription = "Use my location", tint = Color.White)
            }
        }
        state.cities.forEach { city ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { pickCity(city) }
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text(text = city.name, color = Color.White, style = MaterialTheme.typography.subtitle1)
                Text(
                    text = city.region,
                    color = Color.White.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.body2
                )
            }
        }
        state.message?.let { message ->
            Text(
                text = message,
                color = Color.White,
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 16.dp)
            )
        }
    }
}
