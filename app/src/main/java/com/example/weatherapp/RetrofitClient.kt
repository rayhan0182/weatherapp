package com.example.weatherapp

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object RetrofitClient {


    val api: Service by lazy {

      return@lazy  Retrofit.Builder()

            .baseUrl(Constants.Base_url)

            .addConverterFactory(GsonConverterFactory.create())

            .build()

            .create(Service::class.java)
    }

}