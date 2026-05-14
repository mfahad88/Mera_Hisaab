package com.example.merahisaab.credit

import android.app.Dialog
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.databinding.DialogAddCustomerBinding
import com.example.merahisaab.databinding.DialogAddStockBinding
import com.example.merahisaab.model.Credit
import com.example.merahisaab.model.Sales
import com.example.merahisaab.model.Stock
import com.example.merahisaab.viewmodel.KiryanaViewModel

class AddCustomerDialog(
    private val fragment: Fragment,
    private val viewModel: KiryanaViewModel
) {

    private lateinit var dialog: Dialog
    private lateinit var binding: DialogAddCustomerBinding

    fun show() {
        binding = DialogAddCustomerBinding.inflate(fragment.layoutInflater)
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
    }

    private fun setupUI() {
        var selectedItem = ""
        binding.apply {


            // Cancel button
            btnCancel.setOnClickListener {
                dismiss()
            }

            // Add button
            btnAdd.setOnClickListener {
                val nameValue= tvName.text.toString()
                val phoneValue = tvPhone.text.toString()
                val addressValue = tvAddress.text.toString()

                if (nameValue.isNotEmpty() && phoneValue.isNotEmpty() && phoneValue.length==11 && addressValue.isNotEmpty()) {

                    viewModel.addCredit(Credit(
                        partyName = nameValue,
                        phone = phoneValue,
                        address = addressValue
                    )
                    )
                    viewModel.loadCredits()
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