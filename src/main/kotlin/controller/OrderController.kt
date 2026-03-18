package controller

import dto.OrderRequest
import dto.OrderResponse
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import service.OrderService
import java.util.UUID

@RestController
@RequestMapping("/api/orders")
class OrderController(private val orderService: OrderService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createOrder(@RequestBody request: OrderRequest): OrderResponse {
        return orderService.createOrder(request)
    }

    @GetMapping("/{id}")
    fun getOrderById(@PathVariable id: UUID): OrderResponse {
        return orderService.getOrderById(id)
    }

    @PatchMapping("/{id}/status")
    fun updateOrderStatus(@PathVariable id: UUID, @RequestParam status: String): OrderResponse {
        return orderService.updateOrderStatus(id, status)
    }
}