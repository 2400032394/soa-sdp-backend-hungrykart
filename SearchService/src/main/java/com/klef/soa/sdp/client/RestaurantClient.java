package com.klef.soa.sdp.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.klef.soa.sdp.dto.Restaurant;

@FeignClient(name = "RestaurantService")
public interface RestaurantClient {

    @GetMapping("/restaurants")
    List<Restaurant> getAllRestaurants();
}
