package com.example.merahisaab.model

data class Stock(
    val id: Int = 0,
    val productName: String,
    val quantity: Double = 0.0,
    val unit: String,
    val purchasePrice: Double,
    val salePrice: Double
)