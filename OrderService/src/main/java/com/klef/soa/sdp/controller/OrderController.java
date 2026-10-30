package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.entity.Order;
import com.klef.soa.sdp.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // ==========================================
    // ORDER APIs
    // ==========================================

    @PostMapping
    public ResponseEntity<Order> createOrder(
            @RequestBody Order order) {

        return ResponseEntity.ok(
                orderService.createOrder(order)
        );
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {

        return ResponseEntity.ok(
                orderService.getAllOrders()
        );
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(
            @PathVariable Long orderId) {

        Order order =
                orderService.getOrderById(orderId);

        if (order == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(order);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Order>> getOrdersByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                orderService.getOrdersByUser(userId)
        );
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<Order>> getOrdersByRestaurant(
            @PathVariable Long restaurantId) {

        return ResponseEntity.ok(
                orderService.getOrdersByRestaurant(restaurantId)
        );
    }

    @PutMapping("/{orderId}")
    public ResponseEntity<Order> updateOrder(
            @PathVariable Long orderId,
            @RequestBody Order order) {

        Order updated =
                orderService.updateOrder(
                        orderId,
                        order
                );

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<String> deleteOrder(
            @PathVariable Long orderId) {

        boolean deleted =
                orderService.deleteOrder(orderId);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                "Order deleted successfully"
        );
    }

    // ==========================================
    // PAYMENT SERVICE COMMUNICATION
    // ==========================================

    @PostMapping("/payment")
    public ResponseEntity<Object> makePayment(
            @RequestBody Object payment) {

        return ResponseEntity.ok(
                orderService.makePayment(payment)
        );
    }

    @GetMapping("/payment/{paymentId}")
    public ResponseEntity<Object> getPayment(
            @PathVariable Long paymentId) {

        return ResponseEntity.ok(
                orderService.getPayment(paymentId)
        );
    }

    @GetMapping("/payment/order/{orderId}")
    public ResponseEntity<Object> getPaymentsByOrder(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                orderService.getPaymentsByOrder(orderId)
        );
    }

    @PostMapping("/payment/{paymentId}/refund")
    public ResponseEntity<Object> refundPayment(
            @PathVariable Long paymentId) {

        return ResponseEntity.ok(
                orderService.refundPayment(paymentId)
        );
    }
}