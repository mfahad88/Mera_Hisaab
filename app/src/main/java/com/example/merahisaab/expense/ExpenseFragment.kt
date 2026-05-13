package com.example.merahisaab.expense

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
import com.example.merahisaab.databinding.FragmentExpenseBinding
import com.example.merahisaab.purchase.AddPurchaseDialog
import com.example.merahisaab.viewmodel.KiryanaViewModel
import java.util.Date
import java.util.Locale


class ExpenseFragment : Fragment() {
    lateinit var binding: FragmentExpenseBinding
    lateinit var viewModel: KiryanaViewModel
    private lateinit var currentDate:String
    lateinit var expenseAdapter: ExpenseAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentExpenseBinding.inflate(inflater,container,false)
        init()
        setupClicks()
        viewModel.expenses.observe(viewLifecycleOwner){
            val list=it.filter { it.date.equals(currentDate) }
            binding.tvTotalExpense.text = "${list.sumOf { it.amount }}"
            expenseAdapter.submitList(list)
        }
        viewModel.loadExpenses()
        return binding.root
    }

    fun init(){
        viewModel = (requireActivity() as MainActivity).viewModel
        currentDate()
        expenseAdapter= ExpenseAdapter()
        binding.recyclerViewExpenses.apply {
            adapter = expenseAdapter
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL,false)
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
                    viewModel.loadExpenses()
                }
            }

            btnAdd.setOnClickListener {
                AddExpenseDialog(this@ExpenseFragment,currentDate, viewModel).show()
            }
        }
    }
    private fun currentDate(){
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        this.currentDate = sdf.format(Date())
        binding.tvDate.setText(this.currentDate)
    }

}