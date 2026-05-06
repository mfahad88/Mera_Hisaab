package com.example.merahisaab.repository

import android.content.Context
import com.example.merahisaab.Utils.KiryanaDbHelper
import com.example.merahisaab.model.*

class KiryanaRepository(context: Context) {

    private val db = KiryanaDbHelper(context)

    // =====================================================
    // 📦 STOCK
    // =====================================================

    fun addStock(s: Stock) = db.insertStock(s)

    fun getStocks(): List<Stock> = db.getAllStock()

    fun updateStock(s: Stock) = db.updateStock(s)

    fun deleteStock(id: Int) = db.deleteStock(id)

    // =====================================================
    // 👤 CREDIT
    // =====================================================

    fun addCredit(c: Credit) = db.insertCredit(c)

    fun getCredits(): List<Credit> = db.getAllCredit()

    fun updateCredit(c: Credit) = db.updateCredit(c)

    fun deleteCredit(id: Int) = db.deleteCredit(id)

    // =====================================================
    // 🛒 PURCHASE
    // =====================================================

    fun addPurchase(p: Purchase) = db.insertPurchase(p)

    fun getPurchases(): List<Purchase> = db.getAllPurchase()

    fun getPurchaseById(id: Int): Purchase? = db.getPurchaseById(id)

    fun updatePurchase(p: Purchase) = db.updatePurchase(p)

    fun deletePurchase(id: Int) = db.deletePurchase(id)

    // =====================================================
    // 💰 SALES
    // =====================================================

    fun addSale(s: Sales) = db.insertSale(s)

    fun getSales(): List<Sales> = db.getAllSales()

    fun getSaleById(id: Int): Sales? = db.getSaleById(id)

    fun deleteSale(id: Int) = db.deleteSale(id)

    // =====================================================
    // 📒 LEDGER
    // =====================================================

    fun addLedger(l: CreditLedger) = db.insertLedger(l)

    fun getLedger(): List<CreditLedger> = db.getAllLedger()

    fun deleteLedger(id: Int) = db.deleteLedger(id)

    fun getCreditBalance(creditId: Int): Double =
        db.getAllLedger().filter { it.creditId==creditId }.sumOf { it.amount     }

    // =====================================================
    // 💸 EXPENSE
    // =====================================================

    fun addExpense(e: Expense) = db.insertExpense(e)

    fun getExpenses(): List<Expense> = db.getAllExpense()

    fun updateExpense(e: Expense) = db.updateExpense(e)

    fun deleteExpense(id: Int) = db.deleteExpense(id)
}