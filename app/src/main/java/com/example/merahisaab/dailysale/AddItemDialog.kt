package com.example.merahisaab.dailysale

import android.app.Dialog
import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.merahisaab.Utils.GlobalHelper
import com.example.merahisaab.databinding.DialogAddItemBinding
import com.example.merahisaab.model.Sales
import com.example.merahisaab.viewmodel.MainViewModel

class AddItemDialog(
    private val fragment: Fragment,
    private val mainViewModel: MainViewModel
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

                    val selectedSales = mainViewModel.getItems().value
                        ?.firstOrNull { it.name.equals(selectedItem, true) }

                    val sales = Sales(
                        selectedItem,
                        qtyValue.toInt(),
                        selectedSales?.salePrice ?: 0.0
                    )

                    mainViewModel.addSales(sales)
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
        mainViewModel.getItems().observe(fragment.viewLifecycleOwner) { list ->

            val adapter = ArrayAdapter(
                fragment.requireContext(),
                android.R.layout.simple_list_item_1,
                list.map { it.name }
            )

            binding.item.setAdapter(adapter)
        }
    }

    fun dismiss() {
        if (::dialog.isInitialized && dialog.isShowing) {
            dialog.dismiss()
        }
    }
}