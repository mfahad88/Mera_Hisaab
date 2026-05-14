package com.example.merahisaab.credit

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
import com.example.merahisaab.databinding.FragmentCreditBinding
import com.example.merahisaab.viewmodel.KiryanaViewModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [CreditFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CreditFragment : Fragment() {
    lateinit var binding: FragmentCreditBinding
    lateinit var viewModel: KiryanaViewModel
    lateinit var customerAdapter: CustomerAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentCreditBinding.inflate(inflater,container,false)
        init()
        setupObserver()
        viewModel.loadCredits()
        binding.btnAdd.setOnClickListener {
            AddCustomerDialog(this@CreditFragment,viewModel).show()
        }
        return binding.root
    }

    private fun setupObserver() {
        viewModel.credits.observe(viewLifecycleOwner){
            customerAdapter.submitList(it)
        }
    }

    private fun init() {
        viewModel = (requireActivity() as MainActivity).viewModel
        customerAdapter = CustomerAdapter(){
            val fragment = CreditLegderFragment()
            val bundle = Bundle()
            bundle.putInt("creditId",it.id)
            fragment.arguments = bundle
            GlobalHelper.replace(requireActivity() as MainActivity,this.id, fragment)
        }
        binding.recyclerViewCustomer.apply {
            adapter = customerAdapter
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL,false)
        }
    }


}