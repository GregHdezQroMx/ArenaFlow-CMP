package com.jght.sjrqromx.business.sports.arena_flow_cmp.shared.payments.domain

import kotlinx.coroutines.flow.Flow

/**
 * Domain contract for high-stakes payment processing.
 */
interface PaymentRepository {
    val paymentStatus: Flow<PaymentStatus>
    fun getProducts(): Flow<List<Product>>
    suspend fun processPayment(items: List<CartItem>): Result<OrderSummary>
    suspend fun requestRefund(orderId: String, reason: String): Result<Unit>
    fun getOrderHistory(fanId: String): Flow<List<OrderSummary>>
}
