package com.example.merahisaab.repository

import com.example.merahisaab.model.Item
import com.example.merahisaab.model.Party
import com.example.merahisaab.model.Transaction

class KiryanaRepository {

    // -------------------------------
    // CONSTANTS (IMPORTANT FIX)
    // -------------------------------
    object Type {
        const val SALE_CASH = "sale_cash"
        const val SALE_CREDIT = "sale_credit"
        const val PURCHASE = "purchase"
        const val EXPENSE = "expense"
        const val PAYMENT_IN = "payment_in"
        const val PAYMENT_OUT = "payment_out"
    }

    private val parties = mutableListOf<Party>()
    private val items = mutableListOf<Item>()
    private val transactions = mutableListOf<Transaction>()

    private var transactionId = 1

    // -------------------------------
    // INIT SAMPLE DATA 🔥
    // -------------------------------
    init {
        seedData()
    }

    private fun seedData() {

        // Parties (Customers + Suppliers)
        parties.addAll(
            listOf(
                Party(1, "Ali Khan", "customer"),
                Party(2, "Ahmed Raza", "customer"),
                Party(3, "Metro Supplier", "supplier")
            )
        )

        // Items
        items.addAll(
            listOf(
                Item(1, "Sugar", 1,"kg",120.0,150.0),
                Item(2, "Flour", 10,"kg",300.0,350.0),
                Item(3, "Milk Pack",1,"ltr",150.0,170.0),
                Item(4, "Oil",1,"ltr",170.0,200.0)
            )
        )

        // -------------------------------
        // PURCHASE (Stock IN)
        // -------------------------------
        addTransaction(
            Transaction(
                id = 0,
                type = Type.PURCHASE,
                partyId = 3,
                itemId = 1,
                qty = 50.0,
                amount = 7000.0,
                date = "2026-04-25"
            )
        )

        addTransaction(
            Transaction(
                id = 0,
                type = Type.PURCHASE,
                partyId = 3,
                itemId = 2,
                qty = 20.0,
                amount = 24000.0,
                date = "2026-04-25"
            )
        )

        // -------------------------------
        // SALES
        // -------------------------------

        // Cash Sale
        addTransaction(
            Transaction(
                id = 0,
                type = Type.SALE_CASH,
                partyId = null,
                itemId = 1,
                qty = 2.0,
                amount = 320.0,
                date = "2026-04-27"
            )
        )

        // Credit Sale (Udhar)
        addTransaction(
            Transaction(
                id = 0,
                type = Type.SALE_CREDIT,
                partyId = 1,
                itemId = 3,
                qty = 3.0,
                amount = 750.0,
                date = "2026-04-27"
            )
        )

        // -------------------------------
        // PAYMENT RECEIVED
        // -------------------------------
        addTransaction(
            Transaction(
                id = 0,
                type = Type.PAYMENT_IN,
                partyId = 1,
                itemId = null,
                qty = 0.0,
                amount = 300.0,
                date = "2026-04-28"
            )
        )

        // -------------------------------
        // EXPENSE
        // -------------------------------
        addTransaction(
            Transaction(
                id = 0,
                type = Type.EXPENSE,
                partyId = null,
                itemId = null,
                qty = 0.0,
                amount = 2000.0,
                date = "2026-04-28"
            )
        )
    }

    // -------------------------------
    // ADD DATA
    // -------------------------------

    fun addParty(party: Party) {
        parties.add(party)
    }

    fun addItem(item: Item) {
        items.add(item)
    }

    fun addTransaction(transaction: Transaction) {
        transactions.add(transaction.copy(id = transactionId++))
    }

    // -------------------------------
    // SALES
    // -------------------------------

    fun getDailySales(date: String): Pair<Double, Double> {
        val cash = transactions
            .filter { it.date == date && it.type == Type.SALE_CASH }
            .sumOf { it.amount }

        val credit = transactions
            .filter { it.date == date && it.type == Type.SALE_CREDIT }
            .sumOf { it.amount }

        return cash to credit
    }

    // -------------------------------
    // CUSTOMER BALANCE (UDHAR)
    // -------------------------------

    fun getCustomerBalance(partyId: Int): Double {
        return transactions.filter { it.partyId == partyId }
            .sumOf {
                when (it.type) {
                    Type.SALE_CREDIT -> it.amount
                    Type.PAYMENT_IN -> -it.amount
                    else -> 0.0
                }
            }
    }

    // -------------------------------
    // STOCK
    // -------------------------------

    fun getStock(itemId: Int): Double {
        return transactions.filter { it.itemId == itemId }
            .sumOf {
                when (it.type) {
                    Type.PURCHASE -> it.qty
                    Type.SALE_CASH, Type.SALE_CREDIT -> -it.qty
                    else -> 0.0
                }
            }
    }

    // -------------------------------
    // CASH IN HAND
    // -------------------------------

    fun getCashBalance(): Double {
        return transactions.sumOf {
            when (it.type) {
                Type.SALE_CASH, Type.PAYMENT_IN -> it.amount
                Type.EXPENSE, Type.PAYMENT_OUT -> -it.amount
                else -> 0.0
            }
        }
    }

    // -------------------------------
    // PROFIT (IMPROVED)
    // -------------------------------

    fun getProfit(): Double {
        val totalSales = transactions
            .filter { it.type == Type.SALE_CASH || it.type == Type.SALE_CREDIT }
            .sumOf { it.amount }

        val totalPurchase = transactions
            .filter { it.type == Type.PURCHASE }
            .sumOf { it.amount }

        val totalExpense = transactions
            .filter { it.type == Type.EXPENSE }
            .sumOf { it.amount }

        return totalSales - totalPurchase - totalExpense
    }

    // -------------------------------
    // REPORTS
    // -------------------------------

    fun getAllTransactions(): List<Transaction> = transactions

    fun getItems(): List<Item> = items

    fun getParties(): List<Party> = parties
}