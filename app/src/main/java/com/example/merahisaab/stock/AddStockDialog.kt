package com.example.merahisaab.stock

import android.app.Dialog
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.databinding.DialogAddStockBinding
import com.example.merahisaab.model.Sales
import com.example.merahisaab.model.Stock
import com.example.merahisaab.viewmodel.KiryanaViewModel

class AddStockDialog(
    private val fragment: Fragment,
    private val viewModel: KiryanaViewModel
) {

    private lateinit var dialog: Dialog
    private lateinit var binding: DialogAddStockBinding

    fun show() {
        binding = DialogAddStockBinding.inflate(fragment.layoutInflater)
        dialog = Dialog(fragment.requireContext())
        dialog.window?.setSoftInputMode(
            WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
        )
        val width = (fragment.resources.displayMetrics.widthPixels * 0.5).toInt()
        val height = WindowManager.LayoutParams.WRAP_CONTENT

        dialog.apply {
            setContentView(binding.root)
            setTitle("Add Stock")
            setCancelable(false)
            setCanceledOnTouchOutside(false)

            window?.apply {
                setLayout(width, height)
                setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
            }

            show()
        }

        setupUI()
    }

    private fun setupUI() {

        binding.apply {



            // Cancel button
            btnCancel.setOnClickListener {
                dismiss()
            }

            // Add button
            btnAdd.setOnClickListener {
                val nameValue= binding.tvName.text.toString()
                val qtyValue = binding.tvQty.text.toString().toDouble()
                val unitValue= binding.tvUnit.text.toString()
                val saleValue = binding.tvSalePrice.text.toString().toDouble()
                val purchaseValue = binding.tvPurchasePrice.text.toString().toDouble()

                if (nameValue.isNotEmpty() && qtyValue!=null && unitValue.isNotEmpty() && saleValue!=null && purchaseValue!=null) {
                    viewModel.addStock(
                        Stock(productName = nameValue,
                            quantity = qtyValue,
                            unit = unitValue,
                            salePrice = saleValue,
                            purchasePrice = purchaseValue)
                    )
                    viewModel.loadStocks()
                    dismiss()

                } else {
                    GlobalHelper.showAlert(
                        fragment.requireContext(),
                        "Alert",
                        "Please check values"
                    )
                }
            }


        }
    }



    fun dismiss() {
        if (::dialog.isInitialized && dialog.isShowing) {
            dialog.dismiss()
        }
    }
}