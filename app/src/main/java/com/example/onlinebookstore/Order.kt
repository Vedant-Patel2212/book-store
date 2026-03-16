package com.example.onlinebookstore

import java.io.Serializable

data class Order(
    val orderId: String,
    val customerName: String,
    val phoneNumber: String,
    val address: String,
    val books: String,
    val totalPrice: Double,
    val paymentStatus: String = "Paid"
) : Serializable
