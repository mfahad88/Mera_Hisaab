package com.example.merahisaab

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.merahisaab.Utils.DatabaseCopyHelper
import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.credit.CreditFragment
import com.example.merahisaab.dailysale.DailySaleFragment
import com.example.merahisaab.databinding.ActivityMainBinding
import com.example.merahisaab.expense.ExpenseFragment
import com.example.merahisaab.model.Purchase
import com.example.merahisaab.model.Sales
import com.example.merahisaab.purchase.PurchaseFragment
import com.example.merahisaab.stock.StockFragment
import com.example.merahisaab.viewmodel.KiryanaViewModel
import com.example.merahisaab.viewmodel.MainViewModelFactory


class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    lateinit var viewModel: KiryanaViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        DatabaseCopyHelper.copyDatabase(this)
        val factory = MainViewModelFactory()

        viewModel = ViewModelProvider(this).get(KiryanaViewModel::class.java)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.apply {
            dailySale.setOnClickListener {
                GlobalHelper.replace(this@MainActivity,fragmentContainer.id, DailySaleFragment())
            }
            stock.setOnClickListener{
                GlobalHelper.replace(this@MainActivity,fragmentContainer.id, StockFragment())
            }
            purchase.setOnClickListener {
                GlobalHelper.replace(this@MainActivity,fragmentContainer.id, PurchaseFragment())
            }
            expense.setOnClickListener {
                GlobalHelper.replace(this@MainActivity,fragmentContainer.id, ExpenseFragment())
            }
            credit.setOnClickListener {
                GlobalHelper.replace(this@MainActivity,fragmentContainer.id, CreditFragment())
            }
        }
    }
}