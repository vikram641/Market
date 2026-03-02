package com.example.market.home

import androidx.recyclerview.widget.DiffUtil

import com.example.market.models.DataXXX

class BannerDiffCallback  : DiffUtil.ItemCallback<DataXXX>() {
    override fun areItemsTheSame(oldItem: DataXXX, newItem: DataXXX): Boolean {
        return oldItem.id == newItem.id  // compare unique IDs
    }

    override fun areContentsTheSame(oldItem: DataXXX, newItem: DataXXX): Boolean {
        return oldItem == newItem  // full equality check
    }
}