package com.klef.soa.sdp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.klef.soa.sdp.client.CartClient;
import com.klef.soa.sdp.entity.Order;
import com.klef.soa.sdp.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartClient cartClient;

    public OrderService(OrderRepository orderRepository, CartClient cartClient) {
        this.orderRepository = orderRepository;
        this.cartClient = cartClient;
    }

    public Order createOrder(Order order) {

        if (order.getOrderStatus() == null) {
            order.setOrderStatus("PLACED");
        }

        if (order.getPaymentStatus() == null) {
            order.setPaymentStatus("PENDING");
        }

        if (order.getOrderDate() == null) {
            order.setOrderDate(java.time.LocalDateTime.now());
        }

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long orderId) {
        return orderRepository.findById(orderId);
    }

    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getOrdersByRestaurantId(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    public Order updateOrderStatus(Long orderId, String status) {

        Optional<Order> optionalOrder = orderRepository.findById(orderId);

        if (optionalOrder.isEmpty()) {
            return null;
        }

        Order order = optionalOrder.get();
        order.setOrderStatus(status);

        return orderRepository.save(order);
    }

    public boolean deleteOrder(Long orderId) {

        if (!orderRepository.existsById(orderId)) {
            return false;
        }

        orderRepository.deleteById(orderId);
        return true;
    }

    public Object getCartForUser(Long userId) {
        return cartClient.getCartByUserId(userId);
    }
}