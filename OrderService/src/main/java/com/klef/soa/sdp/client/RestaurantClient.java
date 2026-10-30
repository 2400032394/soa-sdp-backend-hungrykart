package com.klef.soa.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "RestaurantService")
public interface RestaurantClient {

    @GetMapping("/api/restaurants/{id}")
    Object getRestaurantById(@PathVariable("id") Long id);
}