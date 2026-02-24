package com.example.weatherapp

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class Modelview: ViewModel() {

    val responslivedata = MutableLiveData<WeatherRespons>()

    val servererror = MutableLiveData<String>()

    private val repo = Repository()

    fun usergetdata(city: String){

        viewModelScope.launch {

            try {

             val udata = repo.regetdata(city)

             responslivedata.postValue(udata)

            }catch (e: Exception){

                servererror.postValue(e.message.toString())

            }



        }



    }



}