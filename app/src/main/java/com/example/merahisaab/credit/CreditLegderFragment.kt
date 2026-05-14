package com.example.merahisaab.credit

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.merahisaab.MainActivity
import com.example.merahisaab.R
import com.example.merahisaab.databinding.FragmentCreditLedgerBinding
import com.example.merahisaab.viewmodel.KiryanaViewModel


class CreditLegderFragment : Fragment() {
    lateinit var binding: FragmentCreditLedgerBinding
    lateinit var viewModel: KiryanaViewModel
    var creditId:Int =0
    lateinit var creditLedgerAdapter: CreditLedgerAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentCreditLedgerBinding.inflate(inflater,container,false)
        creditId=requireArguments().getInt("creditId")

        init()
        setupObserver()
        viewModel.loadLedger()
        viewModel.loadSales()
        return binding.root
    }

    private fun setupObserver() {
        viewModel.ledger.observe(viewLifecycleOwner){list->
            creditLedgerAdapter.submitList(list.filter { it.creditId==creditId })
           val totalSales= viewModel.sales.value?.filter { it.creditId == creditId }?.sumOf { it.total }
            totalSales?.compareTo(0.0)?.let {
                if(it>0){
                    val totalGiven=list.filter { it.creditId==creditId && it.type.equals("Give",true)}.sumOf { it.amount }
                    binding.tvRemainingBalance.text="${totalSales?.minus(totalGiven)?:0.0}"
                }
            }

        }
    }

    private fun init() {
        viewModel = (requireActivity() as MainActivity).viewModel
        creditLedgerAdapter = CreditLedgerAdapter()
        binding.recyclerViewLedger.apply {
            adapter = creditLedgerAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

}