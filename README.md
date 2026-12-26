<img src="screenshots/icon.webp" width="96" alt="App icon" />

# Weather App

An Android weather app for your location or any city, written in Kotlin and Jetpack Compose.

[Watch the demo](https://youtu.be/DyCkm0jojz4) (recorded before the redesign)

## Screenshots

<p>
  <img src="screenshots/1.webp" width="200" alt="Clear sky in Rio de Janeiro" />
  <img src="screenshots/2.webp" width="200" alt="Searching for a city" />
  <img src="screenshots/3.webp" width="200" alt="Rain in Bergen" />
  <img src="screenshots/4.webp" width="200" alt="Mainly clear in Sapporo" />
  <img src="screenshots/5.webp" width="200" alt="Partly cloudy in Tokyo" />
  <img src="screenshots/6.webp" width="200" alt="Seven day forecast" />
</p>

## Features

- Weather for your current location, with the city name found automatically
- Search for any city in the world, and tap the pin to come back to your own
- Temperature, pressure, humidity and wind right now
- The next 24 hours and the next 7 days
- The background follows the weather: golden when it's sunny, deep blue in the rain
- Times are shown in the time zone of the city

## Built with

- Jetpack Compose
- Retrofit and Moshi for the data
- Dagger Hilt for dependency injection
- Coroutines
- Google Play services for location

Weather and city search come from [Open-Meteo](https://open-meteo.com/), which needs no API key.

## Run it

1. Clone the repo and open it in Android Studio.
2. Run it on a phone or emulator with Android 5.0 or newer.
3. Allow location access to see the weather where you are.
