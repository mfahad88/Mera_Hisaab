package com.example.merahisaab.purchase

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.merahisaab.databinding.RowSaleItemBinding
import com.example.merahisaab.model.Purchase
import com.example.merahisaab.model.Sales
import com.example.merahisaab.model.Stock

class PurchaseAdapter : RecyclerView.Adapter<PurchaseAdapter.ItemViewHolder>() {

    private val items = mutableListOf<Purchase>()
    private var product = mutableListOf<Stock>()
    // ViewHolder
    inner class ItemViewHolder(
        private val binding: RowSaleItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Purchase) {
            binding.apply {
                tvItem.text = product.filter { it.id==item.productId }.map { it.productName }.first()
                tvQty.text = item.quantity.toString()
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
    fun submitList(newList: List<Purchase>, productMap: List<Stock>) {
        items.clear()
        product.clear()
        items.addAll(newList)
        product.addAll(productMap)
        notifyDataSetChanged()
    }


}