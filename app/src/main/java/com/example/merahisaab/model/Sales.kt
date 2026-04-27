package com.example.merahisaab.model

data class Sales(
    val name:String,
    val qty:Int,
    val rate:Double,
    val total: Double =qty*rate
)
