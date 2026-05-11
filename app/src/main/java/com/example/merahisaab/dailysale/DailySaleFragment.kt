package com.example.merahisaab.dailysale

import android.icu.text.SimpleDateFormat
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.merahisaab.MainActivity

import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.databinding.FragmentDailySaleBinding
import com.example.merahisaab.viewmodel.KiryanaViewModel
import java.util.Date
import java.util.Locale

/**
 * A simple [androidx.fragment.app.Fragment] subclass.
 * Use the [DailySaleFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class DailySaleFragment : Fragment() {

    private lateinit var binding: FragmentDailySaleBinding
    private lateinit var viewModel: KiryanaViewModel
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
        viewModel = (requireActivity() as MainActivity).viewModel
        adapter = SalesAdapter()
        currentDate()
        binding.tvDate.text=currentDate
        viewModel.loadSales()
        viewModel.loadStocks()
    }

    private fun currentDate(){
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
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
                    format = "yyyy-MM-dd"
                ) {
                    currentDate = it
                    binding.tvDate.text = it
                    viewModel.loadSales()
                    viewModel.loadStocks()
                }
            }

            btnAdd.setOnClickListener {
                AddItemDialog(this@DailySaleFragment,currentDate, viewModel).show()
            }
        }
    }

    // ✅ LiveData Observers
    private fun observeData() {

        viewModel.sales.observe(viewLifecycleOwner) { salesList ->
            val productList = viewModel.stocks.value
            val list=salesList.filter { it.isCredit==false && it.date.equals(currentDate) }
            val totalSales=list.sumOf { it.rate.times(it.quantity) }
            adapter.submitList(list, productList?:emptyList())
            binding.tvTotalSales.text = totalSales.toString()
        }
    }




}