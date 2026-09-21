package com.klef.soa.sdp.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Payment;
import com.klef.soa.sdp.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // Create payment
    public Payment createPayment(Payment payment) {

        if (payment.getPaymentStatus() == null ||
                payment.getPaymentStatus().isEmpty()) {

            payment.setPaymentStatus("SUCCESS");
        }

        if (payment.getTransactionId() == null ||
                payment.getTransactionId().isEmpty()) {

            payment.setTransactionId(
                    "TXN-" + UUID.randomUUID()
            );
        }

        return paymentRepository.save(payment);
    }

    // Get payment by ID
    public Payment getPaymentById(Long paymentId) {

        return paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Payment not found with ID: " + paymentId
                    )
                );
    }

    // Get all payments
    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();
    }

    // Get payments by order
    public List<Payment> getPaymentsByOrderId(
            Long orderId) {

        return paymentRepository.findByOrderId(orderId);
    }

    // Get payments by user
    public List<Payment> getPaymentsByUserId(
            Long userId) {

        return paymentRepository.findByUserId(userId);
    }

    // Update payment status
    public Payment updatePaymentStatus(
            Long paymentId,
            String status) {

        Payment payment = getPaymentById(paymentId);

        payment.setPaymentStatus(status);

        return paymentRepository.save(payment);
    }

    // Refund payment
    public Payment refundPayment(Long paymentId) {

        Payment payment = getPaymentById(paymentId);

        payment.setPaymentStatus("REFUNDED");

        return paymentRepository.save(payment);
    }

    // Delete payment
    public void deletePayment(Long paymentId) {

        Payment payment = getPaymentById(paymentId);

        paymentRepository.delete(payment);
    }
}