package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Order;

public interface OrderService {

    // Create Order
    Order createOrder(Order order);

    // Get All Orders
    List<Order> getAllOrders();

    // Get Order By ID
    Order getOrderById(Long orderId);

    // Get Orders By User
    List<Order> getOrdersByUser(Long userId);

    // Get Orders By Restaurant
    List<Order> getOrdersByRestaurant(Long restaurantId);

    // Update Order
    Order updateOrder(Long orderId, Order updatedOrder);

    // Delete Order
    boolean deleteOrder(Long orderId);

    // Payment Service Communication
    Object makePayment(Object payment);

    Object getPayment(Long paymentId);

    Object getPaymentsByOrder(Long orderId);

    Object refundPayment(Long paymentId);
}