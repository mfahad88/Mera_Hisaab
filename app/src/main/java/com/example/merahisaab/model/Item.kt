package com.example.merahisaab.model

data class Item(
    val id: Int = 0,
    val name: String,
    val unit: String,          // kg, liter, packet
    var stock: Double,
    val salePrice: Double,
    val purchasePrice: Double,
    val lowStockAlert: Double = 0.0
)