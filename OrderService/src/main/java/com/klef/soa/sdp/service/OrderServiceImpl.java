package com.klef.soa.sdp.service;

import java.util.List;
import java.util.function.Supplier;

import org.springframework.stereotype.Service;

import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;

import com.klef.soa.sdp.client.PaymentClient;
import com.klef.soa.sdp.entity.Order;
import com.klef.soa.sdp.repository.OrderRepository;
import com.klef.soa.sdp.client.RestaurantClient;

@Service
public class OrderServiceImpl implements OrderService {
	private final RestaurantClient restaurantClient;

    private final OrderRepository orderRepository;

    private final PaymentClient paymentClient;

    private final CircuitBreakerFactory<?, ?> circuitBreakerFactory;

    public OrderServiceImpl(
            OrderRepository orderRepository,
            PaymentClient paymentClient,
            CircuitBreakerFactory<?, ?> circuitBreakerFactory,
            RestaurantClient restaurantClient) {

        this.orderRepository = orderRepository;
        this.paymentClient = paymentClient;
        this.circuitBreakerFactory = circuitBreakerFactory;
        this.restaurantClient = restaurantClient;
    }

    // =========================
    // CREATE ORDER
    // =========================

    @Override
    public Order createOrder(Order order) {

        var restaurant = restaurantClient.getRestaurantById(
                order.getRestaurantId());

        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found");
        }

        if (!Boolean.TRUE.equals(restaurant.getAvailable())) {
            throw new RuntimeException("Restaurant is not available");
        }

        if (order.getOrderStatus() == null) {
            order.setOrderStatus("PLACED");
        }

        if (order.getPaymentStatus() == null) {
            order.setPaymentStatus("PENDING");
        }

        return orderRepository.save(order);
    }

    // =========================
    // GET ALL ORDERS
    // =========================

    @Override
    public List<Order> getAllOrders() {

        return orderRepository.findAll();
    }

    // =========================
    // GET ORDER BY ID
    // =========================

    @Override
    public Order getOrderById(Long orderId) {

        return orderRepository
                .findById(orderId)
                .orElse(null);
    }

    // =========================
    // GET ORDERS BY USER
    // =========================

    @Override
    public List<Order> getOrdersByUser(Long userId) {

        return orderRepository.findByUserId(userId);
    }

    // =========================
    // GET ORDERS BY RESTAURANT
    // =========================

    @Override
    public List<Order> getOrdersByRestaurant(Long restaurantId) {

        return orderRepository.findByRestaurantId(restaurantId);
    }

    // =========================
    // UPDATE ORDER
    // =========================

    @Override
    public Order updateOrder(Long orderId, Order updatedOrder) {

        Order existingOrder =
                orderRepository.findById(orderId).orElse(null);

        if (existingOrder == null) {
            return null;
        }

        existingOrder.setUserId(updatedOrder.getUserId());

        existingOrder.setRestaurantId(
                updatedOrder.getRestaurantId());

        existingOrder.setTotalAmount(
                updatedOrder.getTotalAmount());

        existingOrder.setOrderStatus(
                updatedOrder.getOrderStatus());

        existingOrder.setPaymentStatus(
                updatedOrder.getPaymentStatus());

        return orderRepository.save(existingOrder);
    }

    // =========================
    // DELETE ORDER
    // =========================

    @Override
    public boolean deleteOrder(Long orderId) {

        if (!orderRepository.existsById(orderId)) {
            return false;
        }

        orderRepository.deleteById(orderId);

        return true;
    }

    // =========================================
    // CIRCUIT BREAKER HELPER METHOD
    // =========================================

    private Object executePaymentCall(Supplier<Object> paymentCall) {

        return circuitBreakerFactory
                .create("paymentService")
                .run(
                        paymentCall,
                        this::paymentFallback
                );
    }

    // =========================================
    // PAYMENT SERVICE COMMUNICATION
    // =========================================

    @Override
    public Object makePayment(Object payment) {

        return executePaymentCall(
                () -> paymentClient.makePayment(payment)
        );
    }

    @Override
    public Object getPayment(Long paymentId) {

        return executePaymentCall(
                () -> paymentClient.getPayment(paymentId)
        );
    }

    @Override
    public Object getPaymentsByOrder(Long orderId) {

        return executePaymentCall(
                () -> paymentClient.getPaymentsByOrder(orderId)
        );
    }

    @Override
    public Object refundPayment(Long paymentId) {

        return executePaymentCall(
                () -> paymentClient.refundPayment(paymentId)
        );
    }

    // =========================================
    // FALLBACK METHOD
    // =========================================

    private Object paymentFallback(Throwable exception) {

        return "FALLBACK: Payment Service is currently unavailable. "
                + "Please try again later.";
    }

}