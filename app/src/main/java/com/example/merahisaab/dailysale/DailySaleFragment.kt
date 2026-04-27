package com.example.merahisaab.dailysale

import android.app.Dialog
import android.icu.text.SimpleDateFormat
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.merahisaab.MainActivity

import com.example.merahisaab.R
import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.databinding.DialogAddItemBinding
import com.example.merahisaab.databinding.FragmentDailySaleBinding
import com.example.merahisaab.model.Sales
import com.example.merahisaab.viewmodel.MainViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale

/**
 * A simple [androidx.fragment.app.Fragment] subclass.
 * Use the [DailySaleFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class DailySaleFragment : Fragment() {

    private lateinit var binding: FragmentDailySaleBinding
    private lateinit var mainViewModel: MainViewModel
    private lateinit var adapter: SalesAdapter
    private lateinit var currentDate:String
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentDailySaleBinding.inflate(inflater, container, false)

        init()
        setupRecyclerView()
        setupClicks()
        observeData()

        return binding.root
    }

    // ✅ Initialize ViewModel & Adapter
    private fun init() {
        mainViewModel = (requireActivity() as MainActivity).viewModel
        adapter = SalesAdapter()
        currentDate()
        binding.tvDate.text=currentDate
    }

    private fun currentDate(){
        val sdf = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
        this.currentDate = sdf.format(Date())

    }

    // ✅ RecyclerView Setup
    private fun setupRecyclerView() {
        binding.recyclerViewSales.apply {
            adapter = this@DailySaleFragment.adapter
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.VERTICAL,
                false
            )
        }
    }

    // ✅ Click Listeners
    private fun setupClicks() {
        binding.apply {

            materialCardDate.setOnClickListener {
                GlobalHelper.showDatePicker(
                    requireContext(),
                    maxDate = System.currentTimeMillis(),
                    format = "dd-MM-yyyy"
                ) {
                    currentDate = it
                    binding.tvDate.text = it
                }
            }

            btnAdd.setOnClickListener {
                AddItemDialog(this@DailySaleFragment, mainViewModel).show()
            }
        }
    }

    // ✅ LiveData Observers
    private fun observeData() {
        mainViewModel.getSales().observe(viewLifecycleOwner) { salesList ->

            val totalSales = salesList.sumOf { it.total }

            adapter.submitList(salesList)
            binding.tvTotalSales.text = totalSales.toString()
        }
    }




}