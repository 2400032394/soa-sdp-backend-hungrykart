
package com.klef.soa.sdp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Duration;

import org.junit.jupiter.api.Test;

import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;

public class CircuitBreakerTest {

    @Test
    void testCircuitBreakerOpensAfterFailures() {

        CircuitBreakerConfig config =
                CircuitBreakerConfig.custom()
                    .slidingWindowSize(10)
                    .minimumNumberOfCalls(5)
                    .failureRateThreshold(50)
                    .waitDurationInOpenState(
                            Duration.ofSeconds(10))
                    .permittedNumberOfCallsInHalfOpenState(3)
                    .build();

        CircuitBreaker circuitBreaker =
                CircuitBreaker.of("RestaurantServiceTest", config);

        // Simulate RestaurantService failures
        for (int i = 0; i < 5; i++) {

            assertThrows(RuntimeException.class, () ->
                circuitBreaker.executeSupplier(() -> {
                    throw new RuntimeException(
                            "RestaurantService unavailable");
                })
            );
        }

        // Verify OPEN state
        assertEquals(
                CircuitBreaker.State.OPEN,
                circuitBreaker.getState());

        System.out.println("Circuit Breaker OPEN Test Passed");

        // Further calls should be rejected
        assertThrows(CallNotPermittedException.class, () ->
            circuitBreaker.executeSupplier(
                    () -> "Restaurant Found")
        );

        System.out.println("Further Calls Blocked Successfully");
    }
}
