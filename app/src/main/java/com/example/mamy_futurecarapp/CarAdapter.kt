package com.example.mamy_futurecarapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.bumptech.glide.Glide
import com.example.mamy_futurecarapp.databinding.ItemCarBinding


class CarAdapter(
    private val context: Context,
    private val carsList: List<FutureCar>
) : BaseAdapter() {
    override fun getCount(): Int = carsList.size

    override fun getItem(p0: Int): Any? = carsList[p0]


    override fun getItemId(p0: Int): Long = p0.toLong()

    override fun getView(
        position: Int,
        converterView: View?,
        parent: ViewGroup?
    ): View? {
        val binding: ItemCarBinding
        val view : View

        if(converterView == null){
            val inflater = LayoutInflater.from(context)
            binding = ItemCarBinding.inflate(inflater, parent, false)
            view = binding.root

            view.tag = binding
        } else {
            view = converterView
            binding = view.tag as ItemCarBinding
        }
        val car = carsList[position]
        binding.carNameTextView.text = car.name
        binding.carYearTextView.text = "Rok: ${car.productionYear}"
        binding.carSpeedTextView.text = "Prędkość: ${car.topSpeed} km/h"

        Glide.with(context)
            .load(car.imageUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(binding.carImageView)


        return view
    }
}