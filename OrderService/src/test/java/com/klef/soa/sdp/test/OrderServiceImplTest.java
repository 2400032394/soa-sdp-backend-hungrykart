
package com.klef.soa.sdp.test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.function.Function;
import java.util.function.Supplier;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.cloud.client.circuitbreaker.CircuitBreaker;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;

import com.klef.soa.sdp.client.PaymentClient;
import com.klef.soa.sdp.client.RestaurantClient;
import com.klef.soa.sdp.repository.OrderRepository;
import com.klef.soa.sdp.service.OrderServiceImpl;

class OrderServiceImplTest {

    private OrderRepository orderRepository;
    private PaymentClient paymentClient;
    private RestaurantClient restaurantClient;
    private CircuitBreakerFactory<?, ?> circuitBreakerFactory;
    private CircuitBreaker circuitBreaker;

    private OrderServiceImpl orderService;

    @BeforeEach
    void setUp() {

        orderRepository = mock(OrderRepository.class);
        paymentClient = mock(PaymentClient.class);
        restaurantClient = mock(RestaurantClient.class);

        circuitBreakerFactory = mock(CircuitBreakerFactory.class);
        circuitBreaker = mock(CircuitBreaker.class);

        when(circuitBreakerFactory.create("paymentService"))
                .thenReturn(circuitBreaker);

        orderService = new OrderServiceImpl(
                orderRepository,
                paymentClient,
                circuitBreakerFactory,
                restaurantClient
        );
    }

    @Test
    void testPaymentServiceCommunication() {

        Object payment = "Payment Request";
        Object response = "Payment Successful";

        when(circuitBreaker.run(
                any(Supplier.class),
                any(Function.class)
        )).thenAnswer(invocation -> {

            Supplier<Object> supplier = invocation.getArgument(0);
            return supplier.get();
        });

        when(paymentClient.makePayment(payment))
                .thenReturn(response);

        Object result = orderService.makePayment(payment);

        assertEquals(response, result);

        verify(paymentClient, times(1))
                .makePayment(payment);
    }

    @Test
    void testPaymentFallback() {

        Object payment = "Payment Request";

        when(circuitBreaker.run(
                any(Supplier.class),
                any(Function.class)
        )).thenAnswer(invocation -> {

            Function<Throwable, Object> fallback =
                    invocation.getArgument(1);

            return fallback.apply(
                    new RuntimeException("Payment Service Down")
            );
        });

        Object result = orderService.makePayment(payment);

        assertTrue(result.toString().contains("FALLBACK"));

        verify(paymentClient, never()).makePayment(payment);
    }

    @Test
    void testGetPaymentCommunication() {

        Object response = "Payment Details";

        when(circuitBreaker.run(
                any(Supplier.class),
                any(Function.class)
        )).thenAnswer(invocation -> {

            Supplier<Object> supplier = invocation.getArgument(0);
            return supplier.get();
        });

        when(paymentClient.getPayment(1L))
                .thenReturn(response);

        Object result = orderService.getPayment(1L);

        assertEquals(response, result);

        verify(paymentClient).getPayment(1L);
    }

    @Test
    void testGetPaymentsByOrder() {

        Object response = "Order Payment Details";

        when(circuitBreaker.run(
                any(Supplier.class),
                any(Function.class)
        )).thenAnswer(invocation -> {

            Supplier<Object> supplier = invocation.getArgument(0);
            return supplier.get();
        });

        when(paymentClient.getPaymentsByOrder(10L))
                .thenReturn(response);

        Object result = orderService.getPaymentsByOrder(10L);

        assertEquals(response, result);

        verify(paymentClient).getPaymentsByOrder(10L);
    }

    @Test
    void testRefundPayment() {

        Object response = "Payment Refunded";

        when(circuitBreaker.run(
                any(Supplier.class),
                any(Function.class)
        )).thenAnswer(invocation -> {

            Supplier<Object> supplier = invocation.getArgument(0);
            return supplier.get();
        });

        when(paymentClient.refundPayment(1L))
                .thenReturn(response);

        Object result = orderService.refundPayment(1L);

        assertEquals(response, result);

        verify(paymentClient).refundPayment(1L);
    }
}
