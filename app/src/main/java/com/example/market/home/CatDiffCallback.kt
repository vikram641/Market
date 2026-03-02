package com.example.market.home

import androidx.recyclerview.widget.DiffUtil
import com.example.market.models.Data

class CatDiffCallback : DiffUtil.ItemCallback<Data>() {
    override fun areItemsTheSame(oldItem: Data, newItem: Data): Boolean {
        return oldItem.id == newItem.id  // compare unique IDs
    }

    override fun areContentsTheSame(oldItem: Data, newItem: Data): Boolean {
        return oldItem == newItem  // full equality check
    }
}