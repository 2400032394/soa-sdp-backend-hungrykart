
package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Payment;

public interface PaymentService {

    // Make Payment
    Payment makePayment(Payment payment);

    // Get Payment By ID
    Payment getPaymentById(Long paymentId);

    // Get Payments By Order ID
    List<Payment> getPaymentsByOrderId(Long orderId);

    // Refund Payment
    Payment refundPayment(Long paymentId);
}

