package com.example.merahisaab.dailysale

import android.app.Dialog
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.databinding.DialogAddItemBinding
import com.example.merahisaab.model.Sales
import com.example.merahisaab.viewmodel.KiryanaViewModel

class AddItemDialog(
    private val fragment: Fragment,
    val currentDate: String,
    private val mainViewModel: KiryanaViewModel
) {

    private lateinit var dialog: Dialog
    private lateinit var binding: DialogAddItemBinding

    fun show() {
        binding = DialogAddItemBinding.inflate(fragment.layoutInflater)
        dialog = Dialog(fragment.requireContext())

        val width = (fragment.resources.displayMetrics.widthPixels * 0.5).toInt()
        val height = WindowManager.LayoutParams.WRAP_CONTENT

        dialog.apply {
            setContentView(binding.root)
            setTitle("Add Item")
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
        mainViewModel.loadStocks()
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

                if (selectedItem.isNotEmpty() && qtyValue.isNotEmpty()) {

                    val selectedSales = mainViewModel.stocks.value
                        ?.firstOrNull { it.productName.equals(selectedItem, true) }

                    mainViewModel.addSale(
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
                   /* val sales = Transaction(
                        selectedItem,
                        qtyValue.toInt(),
                        selectedSales?.salePrice ?: 0.0
                    )

                    mainViewModel.saveTransaction(Transaction(
                        0,
                        "SALES",
                        selectedSales?.id,
                        qtyValue.toDouble(),

                    ))*/
                    dialog.dismiss()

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
        mainViewModel.stocks.observe (fragment.viewLifecycleOwner){list->
            val adapter = ArrayAdapter(fragment.requireContext(),android.R.layout.simple_list_item_1,list.map { it.productName })
            binding.item.adapter=adapter
        }
    }

    fun dismiss() {
        if (::dialog.isInitialized && dialog.isShowing) {
            dialog.dismiss()
        }
    }
}