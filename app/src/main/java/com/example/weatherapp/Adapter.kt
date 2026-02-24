package com.example.weatherapp

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.weatherapp.databinding.ItemsBinding

class Adapter(val wlist: List<Weather>): RecyclerView.Adapter<Adapter.Viewholder>() {


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): Viewholder {

        val bind = ItemsBinding.inflate(LayoutInflater.from(parent.context),parent,false)

       return Viewholder(bind)

    }

    @SuppressLint("SuspiciousIndentation")
    override fun onBindViewHolder(
        holder: Viewholder,
        position: Int
    ) {

        val weather = wlist[position]

        holder.binding.main.text = weather.main

        holder.binding.des.text = weather.description

        Glide.with(holder.itemView.context).load("${Constants.Icon_url}${weather.icon}@2x.png").

        into(holder.binding.viewholder)

    }

    override fun getItemCount(): Int {

      return  wlist.size
    }


    class Viewholder(val binding: ItemsBinding): RecyclerView.ViewHolder(binding.root)
}