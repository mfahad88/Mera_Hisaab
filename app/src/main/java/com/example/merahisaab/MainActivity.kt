package com.example.merahisaab

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.dailysale.DailySaleFragment
import com.example.merahisaab.databinding.ActivityMainBinding
import com.example.merahisaab.stock.StockFragment
import com.example.merahisaab.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    lateinit var viewModel: MainViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        viewModel= ViewModelProvider(this).get(MainViewModel::class.java)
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

        }
    }
}