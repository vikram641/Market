package com.example.market.cart

import androidx.recyclerview.widget.DiffUtil
import com.example.market.models.DataXXXXXX
import com.example.market.models.ItemX

class UserCartDiffCallback : DiffUtil.ItemCallback<ItemX>() {
    override fun areItemsTheSame(oldItem: ItemX, newItem: ItemX): Boolean {
        return oldItem.product_id == newItem.product_id  // compare unique IDs
    }

    override fun areContentsTheSame(oldItem: ItemX, newItem: ItemX): Boolean {
        return oldItem == newItem  // full equality check
    }
}