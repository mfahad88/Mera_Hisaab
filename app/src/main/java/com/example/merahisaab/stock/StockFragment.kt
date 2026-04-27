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
import com.example.merahisaab.viewmodel.MainViewModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [StockFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class StockFragment : Fragment() {
    lateinit var binding: FragmentStockBinding
    lateinit var mainViewModel: MainViewModel
    lateinit var stockAdapter: StockAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentStockBinding.inflate(inflater,container,false)
        init()
        setupObserve()
        return binding.root
    }

    private fun setupObserve() {
        mainViewModel.getItems().observe(viewLifecycleOwner){
            stockAdapter.submitList(it)
        }
    }

    private fun init() {
        mainViewModel = (requireActivity() as MainActivity).viewModel
        stockAdapter = StockAdapter()
        binding.recyclerViewStock.apply {
            adapter= stockAdapter
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL,false)
        }
    }

}