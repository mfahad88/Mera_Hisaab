package com.example.merahisaab.dailysale

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.merahisaab.databinding.RowSaleItemBinding
import com.example.merahisaab.model.Sales

class SalesAdapter : RecyclerView.Adapter<SalesAdapter.ItemViewHolder>() {

    private val items = mutableListOf<Sales>()

    // ViewHolder
    inner class ItemViewHolder(
        private val binding: RowSaleItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Sales) {
            binding.apply {
                tvItem.text = item.name
                tvQty.text = item.qty.toString()
                tvRate.text = item.rate.toString()
                tvTotal.text = item.total.toString()
            }
        }
    }

    // Create ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = RowSaleItemBinding.inflate(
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
    fun submitList(newList: List<Sales>) {
        items.clear()
        items.addAll(newList)
        notifyDataSetChanged()
    }
}