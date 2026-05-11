package com.example.merahisaab.purchase

import android.app.Dialog
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.databinding.DialgAddPurchaseBinding
import com.example.merahisaab.model.Purchase
import com.example.merahisaab.model.Sales
import com.example.merahisaab.viewmodel.KiryanaViewModel

class AddPurchaseDialog(private val fragment: Fragment,
                            val currentDate: String,
                            private val viewModel: KiryanaViewModel) {
    private lateinit var dialog: Dialog
    private lateinit var binding: DialgAddPurchaseBinding

    fun show(){
        binding = DialgAddPurchaseBinding.inflate(fragment.layoutInflater)
        dialog = Dialog(fragment.requireContext())
        val width = (fragment.resources.displayMetrics.widthPixels * 0.5).toInt()
        val height = WindowManager.LayoutParams.WRAP_CONTENT

        dialog.apply {
            setContentView(binding.root)
            setTitle("Add Purchase")
            setCancelable(false)
            setCanceledOnTouchOutside(false)

            window?.apply {
                setLayout(width, height)
                setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
            }

            show()
        }

        setupUI()
        observeData()
    }

    private fun setupUI() {
        var selectedItem = ""
        viewModel.loadStocks()
        binding.apply {

            // Spinner selection
            item.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    selectedItem = parent?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }

            // Cancel button
            btnCancel.setOnClickListener {
                dialog.dismiss()
            }

            // Add button
            btnAdd.setOnClickListener {
                val qtyValue = qty.text.toString()
                val rateValue = tvRate.text.toString()

                if (selectedItem.isNotEmpty() && qtyValue.isNotEmpty() && rateValue.isNotEmpty()) {

                    val selectedSales = viewModel.stocks.value
                        ?.firstOrNull { it.productName.equals(selectedItem, true) }

                    viewModel.addPurchase(
                        Purchase(
                            productId =  selectedSales?.id?:0,
                            quantity = qtyValue.toDouble(),
                            rate = rateValue.toDouble(),
                            total = rateValue.toDouble().times(qtyValue.toDouble()),
                            date = currentDate
                        )
                    )
                    viewModel.addSale(
                        Sales(
                            productId = selectedSales?.id?:0,
                            quantity = qtyValue.toDouble(),
                            creditId = null,
                            date = currentDate,
                            rate = selectedSales?.salePrice?:0.0,
                            isCredit = false,
                            total = qtyValue.toDouble().times(selectedSales?.salePrice?:1.0)
                        )
                    )
                    dismiss()

                } else {
                    GlobalHelper.showAlert(
                        fragment.requireContext(),
                        "Alert",
                        "Please check values"
                    )
                }
            }

            // Dropdown width fix
            item.dropDownWidth = ViewGroup.LayoutParams.MATCH_PARENT
        }
    }
    private fun observeData() {
        viewModel.stocks.observe (fragment.viewLifecycleOwner){list->
            val adapter = ArrayAdapter(fragment.requireContext(),android.R.layout.simple_list_item_1,list.map { it.productName })
            binding.item.adapter=adapter
        }
    }

    fun dismiss() {
        if (::dialog.isInitialized && dialog.isShowing) {
            viewModel.loadPurchases()
            dialog.dismiss()
        }
    }
}