package com.example.merahisaab.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.merahisaab.model.Transaction
import com.example.merahisaab.repository.KiryanaRepository

class KiryanaViewModel(
    private val repo: KiryanaRepository
) : ViewModel() {

    // -------------------------------
    // LIVE DATA
    // -------------------------------

    private val _transactions = MutableLiveData<List<Transaction>>()
    val transactions: LiveData<List<Transaction>> = _transactions

    private val _cashBalance = MutableLiveData<Double>()
    val cashBalance: LiveData<Double> = _cashBalance

    private val _profit = MutableLiveData<Double>()
    val profit: LiveData<Double> = _profit

    private val _dailyCashSale = MutableLiveData<Double>()
    val dailyCashSale: LiveData<Double> = _dailyCashSale

    private val _dailyCreditSale = MutableLiveData<Double>()
    val dailyCreditSale: LiveData<Double> = _dailyCreditSale

    // -------------------------------
    // INIT
    // -------------------------------

    init {
        refresh()
    }

    // -------------------------------
    // SALES
    // -------------------------------

    fun addCashSale(itemId: Int, qty: Double, price: Double, date: String) {
        val amount = qty * price

        repo.addTransaction(
            Transaction(
                id = 0,
                date = date,
                type = KiryanaRepository.Type.SALE_CASH,
                partyId = null, // walk-in customer
                itemId = itemId,
                qty = qty,
                price = price,
                amount = amount
            )
        )

        refresh()
    }

    fun addCreditSale(
        partyId: Int,
        itemId: Int,
        qty: Double,
        price: Double,
        date: String
    ) {
        val amount = qty * price

        repo.addTransaction(
            Transaction(
                id = 0,
                date = date,
                type = KiryanaRepository.Type.SALE_CREDIT,
                partyId = partyId,
                itemId = itemId,
                qty = qty,
                price = price,
                amount = amount
            )
        )

        refresh()
    }

    // -------------------------------
    // PAYMENT (UDHAR RECOVERY)
    // -------------------------------

    fun receivePayment(partyId: Int, amount: Double, date: String) {
        repo.addTransaction(
            Transaction(
                id = 0,
                date = date,
                type = KiryanaRepository.Type.PAYMENT_IN,
                partyId = partyId,
                itemId = null,
                qty = 0.0,
                price = 0.0,
                amount = amount
            )
        )
        refresh()
    }

    // -------------------------------
    // PURCHASE (STOCK IN)
    // -------------------------------

    fun addPurchase(
        partyId: Int,
        itemId: Int,
        qty: Double,
        price: Double,
        date: String
    ) {
        repo.addTransaction(
            Transaction(
                id = 0,
                date = date,
                type = KiryanaRepository.Type.PURCHASE,
                partyId = partyId,
                itemId = itemId,
                qty = qty,
                price = price,
                amount = qty * price
            )
        )
        refresh()
    }

    // -------------------------------
    // EXPENSE
    // -------------------------------

    fun addExpense(amount: Double, note: String, date: String) {
        repo.addTransaction(
            Transaction(
                id = 0,
                date = date,
                type = KiryanaRepository.Type.EXPENSE,
                partyId = null,
                itemId = null,
                qty = 0.0,
                price = 0.0,
                amount = amount,
                note = note
            )
        )
        refresh()
    }

    // -------------------------------
    // EXTRA BUSINESS FUNCTIONS 🔥
    // -------------------------------

    fun getCustomerBalance(partyId: Int): Double {
        return repo.getCustomerBalance(partyId)
    }

    fun getStock(itemId: Int): Double {
        return repo.getStock(itemId)
    }

    fun loadDailySales(date: String) {
        val (cash, credit) = repo.getDailySales(date)
        _dailyCashSale.value = cash
        _dailyCreditSale.value = credit
    }

    // -------------------------------
    // REFRESH (SINGLE SOURCE OF TRUTH)
    // -------------------------------

    private fun refresh() {
        _transactions.value = repo.getAllTransactions()
        _cashBalance.value = repo.getCashBalance()
        _profit.value = repo.getProfit()
    }
}