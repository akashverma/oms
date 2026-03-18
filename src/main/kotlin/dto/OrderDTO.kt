package dto

import java.math.BigDecimal
import java.util.UUID

data class OrderRequest(
    val customerName: String,
    val productName: String,
    val quantity: Int,
    val price: BigDecimal
)

data class OrderResponse(
    val id: UUID,
    val customerName: String,
    val productName: String,
    val quantity: Int,
    val price: BigDecimal,
    val status: String
)