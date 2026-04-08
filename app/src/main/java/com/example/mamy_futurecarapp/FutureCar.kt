package com.example.mamy_futurecarapp

import java.io.Serializable

data class FutureCar(
    val name: String = "",
    val imageUrl: String = "",
    val productionYear: Int = 0,
    val topSpeed: Int = 0,
    val price: Int,
    val deliveryTime: String
) : Serializable