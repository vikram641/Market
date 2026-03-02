package com.example.market.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class RatingX(
    val _id: String,
    val count: Int,
    val rate: Double
): Parcelable