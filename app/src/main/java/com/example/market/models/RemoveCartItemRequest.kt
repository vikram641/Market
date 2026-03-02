package com.example.market.models

data class RemoveCartItemRequest(
    val product_id: String,
    val user_id: String
)