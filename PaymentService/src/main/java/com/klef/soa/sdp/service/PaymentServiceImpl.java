
package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Payment;
import com.klef.soa.sdp.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // =========================
    // MAKE PAYMENT
    // =========================

    @Override
    public Payment makePayment(Payment payment) {

        payment.setPaymentStatus("SUCCESS");

        return paymentRepository.save(payment);
    }

    // =========================
    // GET PAYMENT BY ID
    // =========================

    @Override
    public Payment getPaymentById(Long paymentId) {

        return paymentRepository.findById(paymentId).orElse(null);
    }

    // =========================
    // GET PAYMENTS BY ORDER ID
    // =========================

    @Override
    public List<Payment> getPaymentsByOrderId(Long orderId) {

        return paymentRepository.findByOrderId(orderId);
    }

    // =========================
    // REFUND PAYMENT
    // =========================

    @Override
    public Payment refundPayment(Long paymentId) {

        Payment payment =
                paymentRepository.findById(paymentId).orElse(null);

        if (payment != null) {

            payment.setPaymentStatus("REFUNDED");

            return paymentRepository.save(payment);
        }

        return null;
    }
}

