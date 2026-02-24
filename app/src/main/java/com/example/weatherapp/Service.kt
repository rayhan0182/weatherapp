package com.example.weatherapp
import retrofit2.http.GET
import retrofit2.http.Query

interface Service {

    @GET("data/2.5/weather")

    suspend fun getdata(

        @Query("q")city: String,

        @Query("appid")apikey: String = Constants.Apikey,

        @Query("units")units: String = "Metric"

    ): WeatherRespons



}