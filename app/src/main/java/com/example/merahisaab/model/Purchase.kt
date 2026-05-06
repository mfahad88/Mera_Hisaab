package com.example.merahisaab.model

data class Purchase(
    val id: Int = 0,
    val productId: Int,
    val quantity: Double,
    val rate: Double,
    val total: Double,
    val date: String
)