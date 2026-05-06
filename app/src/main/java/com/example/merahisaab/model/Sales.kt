package com.example.merahisaab.model

data class Sales(
    val id: Int = 0,
    val productId: Int,
    val quantity: Double,
    val rate: Double,
    val total: Double,
    val isCredit: Boolean = false,
    val creditId: Int? = null,
    val date: String
)