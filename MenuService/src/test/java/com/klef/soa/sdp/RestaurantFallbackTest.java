
package com.klef.soa.sdp;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.klef.soa.sdp.client.RestaurantClient;
import com.klef.soa.sdp.client.RestaurantClientFallbackFactory;

public class RestaurantFallbackTest {

    @Test
    void testRestaurantServiceFallback() {

        RestaurantClientFallbackFactory factory =
                new RestaurantClientFallbackFactory();

        RestaurantClient fallback =
                factory.create(
                    new RuntimeException(
                        "RestaurantService unavailable"));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> fallback.getRestaurantById(3L));

        assertTrue(exception.getMessage().contains(
                "RestaurantService is currently unavailable"));

        System.out.println("Restaurant Fallback Test Passed");
    }
}
