package com.example.merahisaab.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.merahisaab.model.*
import com.example.merahisaab.repository.KiryanaRepository

class KiryanaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = KiryanaRepository(application)

    // =====================================================
    // 📦 STOCK
    // =====================================================

    private val _stocks = MutableLiveData<List<Stock>>()
    val stocks: LiveData<List<Stock>> = _stocks

    fun loadStocks() {
        _stocks.value = repository.getStocks()
    }

    fun addStock(s: Stock) {
        repository.addStock(s)
        loadStocks()
    }

    fun updateStock(s: Stock) {
        repository.updateStock(s)
        loadStocks()
    }

    fun deleteStock(id: Int) {
        repository.deleteStock(id)
        loadStocks()
    }

    // =====================================================
    // 👤 CREDIT
    // =====================================================

    private val _credits = MutableLiveData<List<Credit>>()
    val credits: LiveData<List<Credit>> = _credits

    fun loadCredits() {
        _credits.value = repository.getCredits()
    }

    fun addCredit(c: Credit) {
        repository.addCredit(c)
        loadCredits()
    }

    fun updateCredit(c: Credit) {
        repository.updateCredit(c)
        loadCredits()
    }

    fun deleteCredit(id: Int) {
        repository.deleteCredit(id)
        loadCredits()
    }

    // =====================================================
    // 🛒 PURCHASE
    // =====================================================

    private val _purchases = MutableLiveData<List<Purchase>>()
    val purchases: LiveData<List<Purchase>> = _purchases

    fun loadPurchases() {
        _purchases.value = repository.getPurchases()
    }

    fun addPurchase(p: Purchase) {
        repository.addPurchase(p)
        loadPurchases()
        loadStocks() // stock affected
    }

    fun updatePurchase(p: Purchase) {
        repository.updatePurchase(p)
        loadPurchases()
        loadStocks()
    }

    fun deletePurchase(id: Int) {
        repository.deletePurchase(id)
        loadPurchases()
        loadStocks()
    }

    // =====================================================
    // 💰 SALES
    // =====================================================

    private val _sales = MutableLiveData<List<Sales>>()
    val sales: LiveData<List<Sales>> = _sales

    fun loadSales() {
        _sales.value = repository.getSales()
    }

    fun addSale(s: Sales) {
        repository.addSale(s)
        loadSales()
        loadStocks()
        loadLedger()
    }

    fun deleteSale(id: Int) {
        repository.deleteSale(id)
        loadSales()
        loadStocks()
    }

    // =====================================================
    // 📒 LEDGER
    // =====================================================

    private val _ledger = MutableLiveData<List<CreditLedger>>()
    val ledger: LiveData<List<CreditLedger>> = _ledger

    fun loadLedger() {
        _ledger.value = repository.getLedger()
    }

    fun getBalance(creditId: Int): Double {
        return repository.getCreditBalance(creditId)
    }

    // =====================================================
    // 💸 EXPENSE
    // =====================================================

    private val _expenses = MutableLiveData<List<Expense>>()
    val expenses: LiveData<List<Expense>> = _expenses

    fun loadExpenses() {
        _expenses.value = repository.getExpenses()
    }

    fun addExpense(e: Expense) {
        repository.addExpense(e)
        loadExpenses()
    }

    fun updateExpense(e: Expense) {
        repository.updateExpense(e)
        loadExpenses()
    }

    fun deleteExpense(id: Int) {
        repository.deleteExpense(id)
        loadExpenses()
    }
}