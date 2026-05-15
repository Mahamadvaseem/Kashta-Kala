package com.mindmatrix.kashtakala.utils

object CartManager {

    data class CartItem(
        val name: String,
        val price: String,
        val image: Int
    )

    val cartItems = mutableListOf<CartItem>()

    fun addItem(
        name: String,
        price: String,
        image: Int
    ) {

        cartItems.add(
            CartItem(name, price, image)
        )
    }
}