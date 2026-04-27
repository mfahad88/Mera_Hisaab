package com.example.merahisaab.repository

import com.example.merahisaab.model.Item
import com.example.merahisaab.model.Sales

class MainRepository {
    private val itemsList = mutableListOf<Item>(
        Item(
            id = 1,
            name = "Cheeni (Sugar)",
            unit = "kg",
            stock = 40.0,
            salePrice = 160.0,
            purchasePrice = 140.0,
            lowStockAlert = 10.0
        ),

        Item(
            id = 2,
            name = "Doodh (Milk)",
            unit = "packet",
            stock = 25.0,
            salePrice = 220.0,
            purchasePrice = 200.0,
            lowStockAlert = 5.0
        ),

        Item(
            id = 3,
            name = "Tail (Cooking Oil)",
            unit = "liter",
            stock = 15.0,
            salePrice = 550.0,
            purchasePrice = 500.0,
            lowStockAlert = 5.0
        ),

        Item(
            id = 4,
            name = "Chai Patti",
            unit = "gram",
            stock = 5000.0,
            salePrice = 180.0,
            purchasePrice = 150.0,
            lowStockAlert = 1000.0
        ),

        Item(
            id = 5,
            name = "Biscuit",
            unit = "packet",
            stock = 50.0,
            salePrice = 120.0,
            purchasePrice = 100.0,
            lowStockAlert = 10.0
        ),

        Item(
            id = 6,
            name = "Aata (Flour)",
            unit = "kg",
            stock = 80.0,
            salePrice = 140.0,
            purchasePrice = 130.0,
            lowStockAlert = 20.0
        ),

        Item(
            id = 7,
            name = "Anda (Eggs)",
            unit = "dozen",
            stock = 10.0,
            salePrice = 320.0,
            purchasePrice = 300.0,
            lowStockAlert = 3.0
        ),

        Item(
            id = 8,
            name = "Cold Drink",
            unit = "bottle",
            stock = 30.0,
            salePrice = 150.0,
            purchasePrice = 130.0,
            lowStockAlert = 5.0
        )
    )

    private val salesList= mutableListOf<Sales>()

    fun items(): List<Item>{
        return itemsList
    }

    fun addSales(sales: Sales){
        var index=itemsList.indexOfFirst { it.name.equals(sales.name,true) }
        var item = itemsList.get(index)
        item.stock = item.stock.minus(sales.qty)
        itemsList.removeAt(index)
        itemsList.add(index,item)


        salesList.add(sales)
    }

    fun getSales(): MutableList<Sales> {
        return salesList
    }
}