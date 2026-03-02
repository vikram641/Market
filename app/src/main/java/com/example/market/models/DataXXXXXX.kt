package com.example.market.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DataXXXXXX(
    val _id: String,
    val items: List<ItemX>,
    val total: Double,
    val user_id: String
): Parcelable