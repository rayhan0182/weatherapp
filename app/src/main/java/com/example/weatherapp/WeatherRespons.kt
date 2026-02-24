package com.example.weatherapp

data class WeatherRespons(

    val main: Main,

    val weather: List<Weather>

)

data class Main(

    val temp: Float,

    val humidity: Int

)

data class Weather(

    val id: Int,

    val main: String,

    val description: String,

    val icon: String

)
