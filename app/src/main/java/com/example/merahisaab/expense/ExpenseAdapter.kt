package com.example.merahisaab.expense

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.merahisaab.databinding.RowExpenseItemBinding
import com.example.merahisaab.databinding.RowSaleItemBinding
import com.example.merahisaab.model.Expense
import com.example.merahisaab.model.Purchase
import com.example.merahisaab.model.Stock

class ExpenseAdapter : RecyclerView.Adapter<ExpenseAdapter.ItemViewHolder>() {

    private val items = mutableListOf<Expense>()
    // ViewHolder
    inner class ItemViewHolder(
        private val binding: RowExpenseItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Expense) {
            binding.apply {
                tvName.text = item.title
                tvAmount.text = "${item.amount}"
            }
        }
    }

    // Create ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = RowExpenseItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ItemViewHolder(binding)
    }

    // Bind ViewHolder
    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    // Submit list
    fun submitList(newList: List<Expense>) {
        items.clear()
        items.addAll(newList)
        notifyDataSetChanged()
    }


}