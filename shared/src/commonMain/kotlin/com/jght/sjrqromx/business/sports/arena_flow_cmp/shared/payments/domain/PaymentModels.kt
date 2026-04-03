package com.jght.sjrqromx.business.sports.arena_flow_cmp.shared.payments.domain

/**
 * Represents a product available in the stadium.
 */
data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    val imageUrl: String? = null
)

/**
 * Represents an item in the fan's shopping cart.
 */
data class CartItem(
    val product: Product,
    val quantity: Int
)

/**
 * Status of a payment transaction.
 */
sealed class PaymentStatus {
    object Idle : PaymentStatus()
    object Processing : PaymentStatus()
    object Success : PaymentStatus()
    data class Failure(val errorMessage: String) : PaymentStatus()
}

/**
 * Summary of a completed order.
 */
data class OrderSummary(
    val orderId: String,
    val totalAmount: Double,
    val timestamp: Long
)
