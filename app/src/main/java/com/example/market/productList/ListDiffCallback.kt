package com.example.market.productList

import androidx.recyclerview.widget.DiffUtil
import com.example.market.models.DataX

class ListDiffCallback : DiffUtil.ItemCallback<DataX>() {
    override fun areItemsTheSame(oldItem: DataX, newItem: DataX): Boolean {
        return oldItem.id == newItem.id  // compare unique IDs
    }

    override fun areContentsTheSame(oldItem: DataX, newItem: DataX): Boolean {
        return oldItem == newItem  // full equality check
    }
}