package com.klef.soa.sdp.client;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import com.klef.soa.sdp.dto.RestaurantResponse;
import com.klef.soa.sdp.exception.ResourceNotFoundException;

@Component
public class RestaurantClientFallbackFactory
        implements FallbackFactory<RestaurantClient> {

    @Override
    public RestaurantClient create(Throwable cause) {

        return new RestaurantClient() {

            @Override
            public RestaurantResponse getRestaurantById(Long id) {

                if (cause instanceof feign.FeignException.NotFound) {
                    throw new ResourceNotFoundException(
                            "Restaurant not found with ID: " + id);
                }

                throw new RuntimeException(
                        "RestaurantService is currently unavailable. Please try again later.");
            }
        };
    }
}