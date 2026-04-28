package com.example.merahisaab.model
data class Transaction(
    val id: Int,
    val date: String,
    val type: String, // sale_cash, sale_credit, purchase, expense, payment_in, payment_out
    val partyId: Int? = null,
    val itemId: Int? = null,
    val qty: Double = 0.0,
    val price: Double = 0.0,
    val amount: Double,
    val note: String? = null
)