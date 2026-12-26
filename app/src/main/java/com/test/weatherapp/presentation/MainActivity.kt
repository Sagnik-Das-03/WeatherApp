package com.test.weatherapp.presentation

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.test.weatherapp.domain.util.getCityName
import com.test.weatherapp.presentation.components.WeeklyWeatherForecast
import com.test.weatherapp.presentation.ui.theme.WeatherAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: WeatherViewModel by viewModels()
    private lateinit var permissionLauncher: ActivityResultLauncher<Array<String>>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        permissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) {
            viewModel.loadWeatherInfo()
            viewModel.loadWeekWeatherInfo()
        }
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
            )
        )
        setContent {
            WeatherAppTheme {
                val screenwidth = LocalConfiguration.current.screenWidthDp

                HideSystemBars(context = LocalContext.current)
                val context = LocalContext.current
                val city = viewModel.selectedCity?.name ?: remember(viewModel.lat, viewModel.lng) {
                    getCityName(context, viewModel.lat, viewModel.lng)
                }
                // The background takes the colour of the current weather
                val tint by animateColorAsState(
                    targetValue = viewModel.state.weatherInfo?.currentWeatherData?.weatherType?.color
                        ?: Color(0xFF2B5C9E),
                    animationSpec = tween(durationMillis = 800)
                )
                val error = viewModel.state.error ?: viewModel.weekstate.error
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(tint, lerp(tint, Color.Black, 0.6f))
                            )
                        )
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    LocationSearch(
                        state = viewModel.search,
                        onQueryChange = viewModel::searchCities,
                        onCityClick = viewModel::showCity,
                        onCurrentLocationClick = { viewModel.showCity(null) }
                    )
                    if (viewModel.state.isLoading || viewModel.weekstate.isLoading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .padding(top = 160.dp)
                        )
                    } else if (error != null) {
                        Text(
                            text = error,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 160.dp)
                        )
                    } else {
                        WeatherLocationCard(city = city, state = viewModel.state)
                        WeatherCard(state = viewModel.state, screenWidth = screenwidth)
                        WeatherForecast(state = viewModel.state)
                        WeeklyWeatherForecast(state = viewModel.weekstate)
                    }
                }
            }
        }
    }
}

@Composable
fun HideSystemBars(context: Context) {

    DisposableEffect(Unit) {
        val window = context.findActivity()?.window ?: return@DisposableEffect onDispose {}
        val insetsController = WindowCompat.getInsetsController(window, window.decorView)

        insetsController?.apply {
            hide(WindowInsetsCompat.Type.statusBars())
            hide(WindowInsetsCompat.Type.navigationBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }

        onDispose {
            insetsController?.apply {
                show(WindowInsetsCompat.Type.statusBars())
                show(WindowInsetsCompat.Type.navigationBars())
                systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_BARS_BY_SWIPE
            }
        }
    }
}
fun Context.findActivity(): Activity? {
    var context = this
    while (context is ContextWrapper) {
        if (context is Activity) return context
        context = context.baseContext
    }
    return null
}