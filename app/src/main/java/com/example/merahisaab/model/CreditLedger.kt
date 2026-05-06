package com.example.merahisaab.model

data class CreditLedger(
    val id: Int = 0,
    val creditId: Int,
    val amount: Double,
    val type: String, // "GIVE" or "TAKE"
    val date: String
)