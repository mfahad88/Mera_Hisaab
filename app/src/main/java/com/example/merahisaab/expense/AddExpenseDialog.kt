package com.example.merahisaab.expense

import android.app.Dialog
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.databinding.DialgAddPurchaseBinding
import com.example.merahisaab.databinding.DialogAddExpenseBinding
import com.example.merahisaab.model.Expense
import com.example.merahisaab.model.Purchase
import com.example.merahisaab.viewmodel.KiryanaViewModel

class AddExpenseDialog(private val fragment: Fragment,
                        val currentDate: String,
                        private val viewModel: KiryanaViewModel) {
    private lateinit var dialog: Dialog
    private lateinit var binding: DialogAddExpenseBinding

    fun show(){
        binding = DialogAddExpenseBinding.inflate(fragment.layoutInflater)
        dialog = Dialog(fragment.requireContext())
        val width = (fragment.resources.displayMetrics.widthPixels * 0.5).toInt()
        val height = WindowManager.LayoutParams.WRAP_CONTENT

        dialog.apply {
            setContentView(binding.root)
            setTitle("Add Expense")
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
        viewModel.loadStocks()
        binding.apply {


            // Cancel button
            btnCancel.setOnClickListener {
                dismiss()
            }

            // Add button
            btnAdd.setOnClickListener {
                val nameValue=binding.tvName.text.toString()
                val  amountValue = binding.tvAmount.text.toString().toDouble()

                if (nameValue.isNotEmpty() && amountValue!=null) {



                    viewModel.addExpense(
                        Expense(
                            title = nameValue,
                            amount = amountValue,
                            date = currentDate
                        )
                    )
                    viewModel.loadExpenses()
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
            viewModel.loadPurchases()
            dialog.dismiss()
        }
    }
}