package com.example.market.models

data class DataX(
    val cat_id: Int,
    val category: String,
    val description: String,
    val id: Int,
    val image: String,
    val price: Double,
    val rating: Rating,
    val slug: String,
    val title: String,
    val product_id : Int,
)