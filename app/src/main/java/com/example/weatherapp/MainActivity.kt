package com.example.weatherapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.weatherapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    lateinit var modelview: Modelview
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        modelview = ViewModelProvider.create(this)[Modelview::class.java]

        binding.btn.setOnClickListener {
            val city = binding.cityEt.text.toString()
            if(city.isNotEmpty()) modelview.usergetdata(city)
            else Toast.makeText(this, "Enter a city", Toast.LENGTH_SHORT).show()
        }

        modelview.responslivedata.observe(this){weather->

            binding.temp.text = "temp:${weather.main.temp}:humidity:${weather.main.humidity}"

            val adapterdata = Adapter(weather.weather)

            binding.rc.adapter = adapterdata

            Log.d("TAG", "onBindViewHolder: ${weather.weather}")

        }

        modelview.servererror.observe(this){error->

            Toast.makeText(this@MainActivity,"${error}", Toast.LENGTH_LONG).show()

        }

    }
}