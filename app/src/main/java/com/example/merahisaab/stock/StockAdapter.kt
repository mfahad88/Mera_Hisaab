package com.example.merahisaab.stock

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.merahisaab.databinding.RowStockItemBinding
import com.example.merahisaab.model.Stock


class StockAdapter : RecyclerView.Adapter<StockAdapter.ItemViewHolder>() {

    private val items = mutableListOf<Stock>()

    // ViewHolder
    inner class ItemViewHolder(
        private val binding: RowStockItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Stock) {
            binding.apply {
                tvName.text = item.productName
                tvQty.text = "${item.quantity}"
                tvUnit.text = item.unit
                tvSale.text = item.salePrice.toString()
                tvPurchase.text = item.purchasePrice.toString()
                if(item.quantity.compareTo(5.0)<=0){
                    root.setBackgroundColor(Color.RED)
                }else{
                    root.setBackgroundColor(Color.WHITE)
                }
            }
        }
    }

    // Create ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = RowStockItemBinding.inflate(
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
    fun submitList(newList: List<Stock>) {
        items.clear()
        items.addAll(newList)
        notifyDataSetChanged()
    }
}