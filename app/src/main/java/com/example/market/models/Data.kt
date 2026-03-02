package com.example.market.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Data(
    val cat_icon: String,
    val cat_name: String,
    val id: Int
):Parcelable