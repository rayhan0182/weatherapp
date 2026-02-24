package com.example.weatherapp

class Repository {

    val Apiser = RetrofitClient.api

    suspend fun regetdata(city: String) = Apiser.getdata(city)


}