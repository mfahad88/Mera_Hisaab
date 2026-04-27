package com.example.merahisaab.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.merahisaab.model.Item
import com.example.merahisaab.model.Sales
import com.example.merahisaab.repository.MainRepository

class MainViewModel: ViewModel() {

    private val mutableLiveData= MutableLiveData<List<Item>>()
    private val mutableLiveDataSales= MutableLiveData<List<Sales>>()
    private val repository = MainRepository()

    fun getItems(): MutableLiveData<List<Item>> {
        mutableLiveData.value=repository.items()
        return mutableLiveData
    }

    fun addSales(sales: Sales){
        repository.addSales(sales)
        getSales()
        getItems()
    }

    fun getSales(): MutableLiveData<List<Sales>> {
        mutableLiveDataSales.value = repository.getSales()
        return mutableLiveDataSales
    }
}