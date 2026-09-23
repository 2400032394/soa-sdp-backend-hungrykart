package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klef.soa.sdp.client.PaymentClient;
import com.klef.soa.sdp.entity.Order;
import com.klef.soa.sdp.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    private final PaymentClient paymentClient;

    public OrderService(
            OrderRepository orderRepository,
            PaymentClient paymentClient) {

        this.orderRepository = orderRepository;
        this.paymentClient = paymentClient;
    }

    // =========================
    // CREATE ORDER
    // =========================

    public Order createOrder(Order order) {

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

    public List<Order> getAllOrders() {

        return orderRepository.findAll();
    }

    // =========================
    // GET ORDER BY ID
    // =========================

    public Order getOrderById(Long orderId) {

        return orderRepository
                .findById(orderId)
                .orElse(null);
    }

    // =========================
    // GET ORDERS BY USER
    // =========================

    public List<Order> getOrdersByUser(Long userId) {

        return orderRepository.findByUserId(userId);
    }

    // =========================
    // GET ORDERS BY RESTAURANT
    // =========================

    public List<Order> getOrdersByRestaurant(Long restaurantId) {

        return orderRepository.findByRestaurantId(restaurantId);
    }

    // =========================
    // UPDATE ORDER
    // =========================

    public Order updateOrder(
            Long orderId,
            Order updatedOrder) {

        Order existingOrder =
                orderRepository
                .findById(orderId)
                .orElse(null);

        if (existingOrder == null) {
            return null;
        }

        existingOrder.setUserId(
                updatedOrder.getUserId());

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

    public boolean deleteOrder(Long orderId) {

        if (!orderRepository.existsById(orderId)) {
            return false;
        }

        orderRepository.deleteById(orderId);

        return true;
    }

    // ==================================================
    // PAYMENT SERVICE COMMUNICATION
    // ==================================================

    public Object makePayment(Object payment) {

        return paymentClient.makePayment(payment);
    }

    public Object getPayment(Long paymentId) {

        return paymentClient.getPayment(paymentId);
    }

    public Object getPaymentsByOrder(Long orderId) {

        return paymentClient.getPaymentsByOrder(orderId);
    }

    public Object refundPayment(Long paymentId) {

        return paymentClient.refundPayment(paymentId);
    }
}