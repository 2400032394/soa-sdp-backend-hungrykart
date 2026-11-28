package com.klef.soa.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "PaymentService")
public interface PaymentClient {

    @PostMapping("/api/payments")
    Object makePayment(@RequestBody Object payment);

    @GetMapping("/api/payments/{paymentId}")
    Object getPayment(
            @PathVariable("paymentId") Long paymentId);

    @GetMapping("/api/payments/order/{orderId}")
    Object getPaymentsByOrder(
            @PathVariable("orderId") Long orderId);

    @PostMapping("/api/payments/{paymentId}/refund")
    Object refundPayment(
            @PathVariable("paymentId") Long paymentId);
}