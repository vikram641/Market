package com.example.market.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ItemX(
    val image: String,
    val name: String,
    val price: String,
    val product_id: String,
    val quantity: Int
): Parcelable