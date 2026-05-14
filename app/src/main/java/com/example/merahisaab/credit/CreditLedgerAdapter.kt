package com.example.merahisaab.credit

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.merahisaab.R
import com.example.merahisaab.databinding.RowCreditLedgerBinding
import com.example.merahisaab.model.CreditLedger
import java.text.NumberFormat
import java.util.Locale

class CreditLedgerAdapter: RecyclerView.Adapter<CreditLedgerAdapter.ViewHolder>() {
    private val list: MutableList<CreditLedger> = mutableListOf()
    inner class ViewHolder(
        private val binding: RowCreditLedgerBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CreditLedger) {

            binding.apply {

                tvDate.text = item.date

                tvType.text = item.type

                tvAmount.text = formatAmount(item.amount)

                if (item.type.equals("GIVE", true)) {

                    tvType.setTextColor(
                        ContextCompat.getColor(
                            root.context,
                            R.color.red
                        )
                    )

                    tvAmount.setTextColor(
                        ContextCompat.getColor(
                            root.context,
                            R.color.red
                        )
                    )

                    tvType.text = "Udhar Diya"

                } else {

                    tvType.setTextColor(
                        ContextCompat.getColor(
                            root.context,
                            R.color.green
                        )
                    )

                    tvAmount.setTextColor(
                        ContextCompat.getColor(
                            root.context,
                            R.color.green
                        )
                    )

                    tvType.text = "Payment Received"
                }
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding = RowCreditLedgerBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        holder.bind(list[position])
    }

    override fun getItemCount(): Int {
        return list.size
    }

    fun submitList(newList: List<CreditLedger>) {

        list.clear()

        list.addAll(newList)

        notifyDataSetChanged()
    }

    private fun formatAmount(amount: Double): String {

        return "Rs. ${
            NumberFormat.getNumberInstance(Locale.US)
                .format(amount)
        }"
    }
}