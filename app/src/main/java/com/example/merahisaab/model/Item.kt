package com.example.merahisaab.model

data class Item(
    val id: Int,
    val name: String,
    val qty:Int,
    val unit: String,
    val costPrice: Double,
    val salePrice: Double
)