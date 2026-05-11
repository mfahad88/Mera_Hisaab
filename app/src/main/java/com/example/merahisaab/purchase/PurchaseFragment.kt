package com.example.merahisaab.purchase

import android.icu.text.SimpleDateFormat
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.merahisaab.MainActivity
import com.example.merahisaab.R
import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.dailysale.DailySaleFragment
import com.example.merahisaab.databinding.FragmentPurchaseBinding
import com.example.merahisaab.viewmodel.KiryanaViewModel
import java.util.Date
import java.util.Locale


class PurchaseFragment : Fragment() {
    lateinit var binding: FragmentPurchaseBinding
    lateinit var viewModel: KiryanaViewModel
    private lateinit var currentDate:String
    lateinit var purchaseAdapter: PurchaseAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentPurchaseBinding.inflate(inflater,container,false)
        init()

        setupRecyclerview()
        setObserver()
        setupClicks()
        viewModel.loadPurchases()
        viewModel.loadStocks()
        return binding.root
    }

    private fun setObserver() {
        viewModel.purchases.observe(viewLifecycleOwner){list->
            val stocks=viewModel.stocks.value
            val purchases=list.filter { it.date.equals(currentDate,true) }
            purchaseAdapter.submitList(purchases,stocks?:emptyList())

            binding.tvTotalPurchase.text = purchases.sumOf { it.quantity.times(it.rate) }.toString()

        }
    }

    private fun setupClicks() {
        binding.apply {

            materialCardDate.setOnClickListener {
                GlobalHelper.showDatePicker(
                    requireContext(),
                    maxDate = System.currentTimeMillis(),
                    format = "yyyy-MM-dd"
                ) {
                    currentDate = it
                    binding.tvDate.text = it
                    viewModel.loadPurchases()
                    viewModel.loadStocks()
                }
            }

            btnAdd.setOnClickListener {
                AddPurchaseDialog(this@PurchaseFragment,currentDate, viewModel).show()
            }
        }
    }

    private fun currentDate(){
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        this.currentDate = sdf.format(Date())
        binding.tvDate.setText(this.currentDate)
    }

    private fun setupRecyclerview() {
        binding.recyclerViewSales.apply {
            layoutManager= LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL,false)
            adapter= purchaseAdapter
        }
    }

    private fun init() {
        viewModel=(requireActivity() as MainActivity).viewModel
        purchaseAdapter = PurchaseAdapter()

        currentDate()
    }


}