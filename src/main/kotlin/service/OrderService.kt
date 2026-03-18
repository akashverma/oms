package service

import dto.OrderRequest
import dto.OrderResponse
import entity.Order
import entity.OrderStatus
import org.springframework.stereotype.Service
import repository.OrderRepository
import java.util.UUID

@Service
class OrderService(private val orderRepository: OrderRepository) {

    fun createOrder(request: OrderRequest): OrderResponse {
        val order = orderRepository.save(
            Order(
                customerName = request.customerName,
                productName = request.productName,
                quantity = request.quantity,
                price = request.price
            )
        )
        return order.toResponse()
    }

    fun getOrderById(id: UUID): OrderResponse {
        val order = orderRepository.findById(id).orElseThrow { IllegalArgumentException("Order not found") }
        return order.toResponse()
    }

    fun updateOrderStatus(id: UUID, status: String): OrderResponse {
        val order = orderRepository.findById(id).orElseThrow { IllegalArgumentException("Order not found") }
        val updatedOrder = order.copy(status = OrderStatus.valueOf(status))
        return orderRepository.save(updatedOrder).toResponse()
    }

    private fun Order.toResponse() = OrderResponse(
        id = this.id!!,
        customerName = this.customerName,
        productName = this.productName,
        quantity = this.quantity,
        price = this.price,
        status = this.status.name
    )
}