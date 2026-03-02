package com.example.market.models

data class AddToCartRequest(
    val name: String,
    val price: String,
    val product_id: String,
    val quantity: Int,
    val user_id: String
)