package com.example.merahisaab.Utils

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.merahisaab.model.*

class KiryanaDbHelper(context: Context) :
    SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

    companion object {
        const val DB_NAME = "kiryana.db"
        const val DB_VERSION = 1

        const val TABLE_STOCK = "stock"
        const val TABLE_CREDIT = "credit"
        const val TABLE_PURCHASE = "purchase"
        const val TABLE_SALES = "sales"
        const val TABLE_LEDGER = "credit_ledger"
        const val TABLE_EXPENSE = "expense"
    }

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL("""
    CREATE TABLE IF NOT EXISTS $TABLE_STOCK (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        product_name TEXT,
        quantity REAL,
        unit TEXT,
        purchase_price REAL,
        sale_price REAL
    )
""")

        db.execSQL("""
    CREATE TABLE IF NOT EXISTS $TABLE_CREDIT (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        party_name TEXT,
        phone TEXT,
        address TEXT
    )
""")

        db.execSQL("""
    CREATE TABLE IF NOT EXISTS $TABLE_PURCHASE (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        product_id INTEGER,
        quantity REAL,
        rate REAL,
        total REAL,
        date TEXT
    )
""")

        db.execSQL("""
    CREATE TABLE IF NOT EXISTS $TABLE_SALES (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        product_id INTEGER,
        quantity REAL,
        rate REAL,
        total REAL,
        is_credit INTEGER,
        credit_id INTEGER,
        date TEXT
    )
""")

        db.execSQL("""
    CREATE TABLE IF NOT EXISTS $TABLE_LEDGER (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        credit_id INTEGER,
        amount REAL,
        type TEXT,
        date TEXT
    )
""")

        db.execSQL("""
    CREATE TABLE IF NOT EXISTS $TABLE_EXPENSE (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        title TEXT,
        amount REAL,
        date TEXT
    )
""")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        /*db.execSQL("DROP TABLE IF EXISTS $TABLE_STOCK")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CREDIT")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PURCHASE")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_SALES")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_LEDGER")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_EXPENSE")
        onCreate(db)*/
    }

    // =====================================================
    // 📦 STOCK CRUD
    // =====================================================

    fun insertStock(s: Stock) = writableDatabase.insert(TABLE_STOCK, null, ContentValues().apply {
        put("product_name", s.productName)
        put("quantity", s.quantity)
        put("unit", s.unit)
        put("purchase_price", s.purchasePrice)
        put("sale_price", s.salePrice)
    })

    fun getAllStock(): List<Stock> {
        val list = mutableListOf<Stock>()
        val c = readableDatabase.rawQuery("SELECT * FROM $TABLE_STOCK", null)
        while (c.moveToNext()) {
            list.add(
                Stock(
                    c.getInt(0),
                    c.getString(1),
                    c.getDouble(2),
                    c.getString(3),
                    c.getDouble(4),
                    c.getDouble(5)
                )
            )
        }
        c.close()
        return list
    }

    fun getStockById(stockId:Int): Stock? {
       val cursor = readableDatabase.rawQuery("SELECT * FROM $TABLE_STOCK WHERE id = ?",arrayOf(stockId.toString()))
        var stock: Stock? = null

        if (cursor.moveToFirst()) {
            stock = Stock(
                cursor.getInt(0),
                cursor.getString(1),
                cursor.getDouble(2),
                cursor.getString(3),
                cursor.getDouble(4),
                cursor.getDouble(5)
            )
        }

        cursor.close()
        return stock
    }

    fun updateStock(s: Stock) = writableDatabase.update(
        TABLE_STOCK,
        ContentValues().apply {
            put("product_name", s.productName)
            put("quantity", s.quantity)
            put("unit", s.unit)
            put("purchase_price", s.purchasePrice)
            put("sale_price", s.salePrice)
        },
        "id=?",
        arrayOf(s.id.toString())
    )

    fun deleteStock(id: Int) =
        writableDatabase.delete(TABLE_STOCK, "id=?", arrayOf(id.toString()))

    // =====================================================
    // 👤 CREDIT CRUD
    // =====================================================

    fun insertCredit(c: Credit) = writableDatabase.insert(TABLE_CREDIT, null, ContentValues().apply {
        put("party_name", c.partyName)
        put("phone", c.phone)
        put("address", c.address)
    })

    fun getAllCredit(): List<Credit> {
        val list = mutableListOf<Credit>()
        val c = readableDatabase.rawQuery("SELECT * FROM $TABLE_CREDIT", null)
        while (c.moveToNext()) {
            list.add(Credit(c.getInt(0), c.getString(1), c.getString(2), c.getString(3)))
        }
        c.close()
        return list
    }

    fun updateCredit(c: Credit) = writableDatabase.update(
        TABLE_CREDIT,
        ContentValues().apply {
            put("party_name", c.partyName)
            put("phone", c.phone)
            put("address", c.address)
        },
        "id=?",
        arrayOf(c.id.toString())
    )

    fun deleteCredit(id: Int) =
        writableDatabase.delete(TABLE_CREDIT, "id=?", arrayOf(id.toString()))

    // =====================================================
    // 🛒 PURCHASE CRUD (stock +)
    // =====================================================

    fun insertPurchase(p: Purchase): Long {
        val db = writableDatabase
        db.beginTransaction()
        try {
            val id = db.insert(TABLE_PURCHASE, null, ContentValues().apply {
                put("product_id", p.productId)
                put("quantity", p.quantity)
                put("rate", p.rate)
                put("total", p.total)
                put("date", p.date)
            })

            db.execSQL(
                "UPDATE $TABLE_STOCK SET quantity = quantity + ?, purchase_price=? WHERE id = ?",
                arrayOf(p.quantity,p.rate, p.productId)
            )

            db.setTransactionSuccessful()
            return id
        } finally {
            db.endTransaction()
        }
    }

    fun getAllPurchase(): List<Purchase> {
        val list = mutableListOf<Purchase>()
        val c = readableDatabase.rawQuery("SELECT * FROM $TABLE_PURCHASE", null)

        while (c.moveToNext()) {
            list.add(
                Purchase(
                    c.getInt(0),
                    c.getInt(1),
                    c.getDouble(2),
                    c.getDouble(3),
                    c.getDouble(4),
                    c.getString(5)
                )
            )
        }
        c.close()
        return list
    }
    fun getPurchaseById(id: Int): Purchase? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_PURCHASE WHERE id = ?",
            arrayOf(id.toString())
        )

        var purchase: Purchase? = null

        if (cursor.moveToFirst()) {
            purchase = Purchase(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                productId = cursor.getInt(cursor.getColumnIndexOrThrow("product_id")),
                quantity = cursor.getDouble(cursor.getColumnIndexOrThrow("quantity")),
                rate = cursor.getDouble(cursor.getColumnIndexOrThrow("rate")),
                total = cursor.getDouble(cursor.getColumnIndexOrThrow("total")),
                date = cursor.getString(cursor.getColumnIndexOrThrow("date"))
            )
        }

        cursor.close()
        return purchase
    }

    fun updatePurchase(p: Purchase): Int {
        val db = writableDatabase
        db.beginTransaction()
        try {
            val old = getPurchaseById(p.id) ?: return 0

            val rows = db.update(TABLE_PURCHASE, ContentValues().apply {
                put("product_id", p.productId)
                put("quantity", p.quantity)
                put("rate", p.rate)
                put("total", p.total)
                put("date", p.date)
            }, "id=?", arrayOf(p.id.toString()))

            val diff = p.quantity - old.quantity

            db.execSQL(
                "UPDATE $TABLE_STOCK SET quantity = quantity + ? WHERE id = ?",
                arrayOf(diff, p.productId)
            )

            db.setTransactionSuccessful()
            return rows
        } finally {
            db.endTransaction()
        }
    }

    fun deletePurchase(id: Int): Int {
        val db = writableDatabase
        db.beginTransaction()
        try {
            val old = getPurchaseById(id) ?: return 0

            val rows = db.delete(TABLE_PURCHASE, "id=?", arrayOf(id.toString()))

            db.execSQL(
                "UPDATE $TABLE_STOCK SET quantity = quantity - ? WHERE id = ?",
                arrayOf(old.quantity, old.productId)
            )

            db.setTransactionSuccessful()
            return rows
        } finally {
            db.endTransaction()
        }
    }

    // =====================================================
    // 💰 SALES CRUD (stock -, ledger +)
    // =====================================================

    fun insertSale(s: Sales): Long {
        val db = writableDatabase
        db.beginTransaction()
        try {
            val id = db.insert(TABLE_SALES, null, ContentValues().apply {
                put("product_id", s.productId)
                put("quantity", s.quantity)
                put("rate", s.rate)
                put("total", s.total)
                put("is_credit", if (s.isCredit) 1 else 0)
                put("credit_id", s.creditId)
                put("date", s.date)
            })

            db.execSQL(
                "UPDATE $TABLE_STOCK SET quantity = quantity - ? WHERE id = ?",
                arrayOf(s.quantity, s.productId)
            )

            if (s.isCredit && s.creditId != null) {
                db.insert(TABLE_LEDGER, null, ContentValues().apply {
                    put("credit_id", s.creditId)
                    put("amount", s.total)
                    put("type", "GIVE")
                    put("date", s.date)
                })
            }

            db.setTransactionSuccessful()
            return id
        } finally {
            db.endTransaction()
        }
    }

    fun getAllSales(): List<Sales> {
        val list = mutableListOf<Sales>()
        val c = readableDatabase.rawQuery("SELECT * FROM $TABLE_SALES", null)

        while (c.moveToNext()) {
            list.add(
                Sales(
                    c.getInt(0),
                    c.getInt(1),
                    c.getDouble(2),
                    c.getDouble(3),
                    c.getDouble(4),
                    c.getInt(5) == 1,
                    c.getInt(6).let { if (it == 0) null else it },
                    c.getString(7)
                )
            )
        }
        c.close()
        return list
    }

    fun deleteSale(id: Int): Int {
        val db = writableDatabase
        db.beginTransaction()
        try {
            val old = getSaleById(id) ?: return 0

            val rows = db.delete(TABLE_SALES, "id=?", arrayOf(id.toString()))

            db.execSQL(
                " $TABLE_STOCK SET quantity = quantity + ? WHERE id = ?",
                arrayOf(old.quantity, old.productId)
            )

            db.setTransactionSuccessful()
            return rows
        } finally {
            db.endTransaction()
        }
    }

    fun getSaleById(id: Int): Sales? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_SALES WHERE id = ?",
            arrayOf(id.toString())
        )

        var sale: Sales? = null

        if (cursor.moveToFirst()) {
            sale = Sales(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                productId = cursor.getInt(cursor.getColumnIndexOrThrow("product_id")),
                quantity = cursor.getDouble(cursor.getColumnIndexOrThrow("quantity")),
                rate = cursor.getDouble(cursor.getColumnIndexOrThrow("rate")),
                total = cursor.getDouble(cursor.getColumnIndexOrThrow("total")),
                isCredit = cursor.getInt(cursor.getColumnIndexOrThrow("is_credit")) == 1,
                creditId = cursor.getInt(cursor.getColumnIndexOrThrow("credit_id")).let {
                    if (it == 0) null else it
                },
                date = cursor.getString(cursor.getColumnIndexOrThrow("date"))
            )
        }

        cursor.close()
        return sale
    }

    // =====================================================
    // 📒 LEDGER CRUD
    // =====================================================

    fun insertLedger(l: CreditLedger) =
        writableDatabase.insert(TABLE_LEDGER, null, ContentValues().apply {
            put("credit_id", l.creditId)
            put("amount", l.amount)
            put("type", l.type)
            put("date", l.date)
        })

    fun getAllLedger(): List<CreditLedger> {
        val list = mutableListOf<CreditLedger>()
        val c = readableDatabase.rawQuery("SELECT * FROM $TABLE_LEDGER", null)

        while (c.moveToNext()) {
            list.add(
                CreditLedger(
                    c.getInt(0),
                    c.getInt(1),
                    c.getDouble(2),
                    c.getString(3),
                    c.getString(4)
                )
            )
        }
        c.close()
        return list
    }

    fun deleteLedger(id: Int) =
        writableDatabase.delete(TABLE_LEDGER, "id=?", arrayOf(id.toString()))

    // =====================================================
    // 💸 EXPENSE CRUD
    // =====================================================

    fun insertExpense(e: Expense) =
        writableDatabase.insert(TABLE_EXPENSE, null, ContentValues().apply {
            put("title", e.title)
            put("amount", e.amount)
            put("date", e.date)
        })

    fun getAllExpense(): List<Expense> {
        val list = mutableListOf<Expense>()
        val c = readableDatabase.rawQuery("SELECT * FROM $TABLE_EXPENSE", null)

        while (c.moveToNext()) {
            list.add(
                Expense(
                    c.getInt(0),
                    c.getString(1),
                    c.getDouble(2),
                    c.getString(3)
                )
            )
        }
        c.close()
        return list
    }

    fun updateExpense(e: Expense) = writableDatabase.update(
        TABLE_EXPENSE,
        ContentValues().apply {
            put("title", e.title)
            put("amount", e.amount)
            put("date", e.date)
        },
        "id=?",
        arrayOf(e.id.toString())
    )

    fun deleteExpense(id: Int) =
        writableDatabase.delete(TABLE_EXPENSE, "id=?", arrayOf(id.toString()))
}