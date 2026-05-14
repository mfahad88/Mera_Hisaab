package com.example.merahisaab.credit
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.merahisaab.databinding.RowCustomerItemBinding
import com.example.merahisaab.databinding.RowSaleItemBinding
import com.example.merahisaab.model.Credit
import com.example.merahisaab.model.Sales
import com.example.merahisaab.model.Stock

class CustomerAdapter( private val onItemClick: (Credit) -> Unit) : RecyclerView.Adapter<CustomerAdapter.ItemViewHolder>() {

    private val items = mutableListOf<Credit>()
    // ViewHolder
    inner class ItemViewHolder(
        private val binding: RowCustomerItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Credit) {
            binding.apply {
                tvName.text = item.partyName
                tvPhone.text = item.phone
                tvAddress.text = item.address
            }
        }
    }

    // Create ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = RowCustomerItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ItemViewHolder(binding)
    }

    // Bind ViewHolder
    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.bind(items[position])
        holder.itemView.setOnClickListener {
            onItemClick(items[position])
        }
    }

    override fun getItemCount(): Int = items.size

    // Submit list
    fun submitList(newList: List<Credit>) {
        items.clear()
        items.addAll(newList)
        notifyDataSetChanged()
    }


}