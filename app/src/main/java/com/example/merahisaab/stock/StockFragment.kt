package com.example.merahisaab.stock

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.merahisaab.MainActivity
import com.example.merahisaab.R
import com.example.merahisaab.databinding.FragmentStockBinding
import com.example.merahisaab.viewmodel.KiryanaViewModel


/**
 * A simple [Fragment] subclass.
 * Use the [StockFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class StockFragment : Fragment() {
    lateinit var binding: FragmentStockBinding
    lateinit var viewModel: KiryanaViewModel
    lateinit var stockAdapter: StockAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentStockBinding.inflate(inflater,container,false)
        init()
        setupObserver()
        viewModel.loadStocks()

        binding.btnAdd.setOnClickListener {
            AddStockDialog(this@StockFragment,viewModel).show()
        }

        return binding.root
    }

    private fun setupObserver() {
        viewModel.stocks.observe(viewLifecycleOwner){list->
            stockAdapter.submitList(list)
        }
    }

    private fun init() {
        viewModel = (requireActivity() as MainActivity).viewModel
        stockAdapter = StockAdapter()

        binding.recyclerViewStock.apply {
            adapter= stockAdapter
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL,false)
        }
    }

}