package com.example.shoppinglist

data class ShoppingItem(
    val id: Long,
    val name: String,
    val quantity: Int,
    val bought: Boolean
)
