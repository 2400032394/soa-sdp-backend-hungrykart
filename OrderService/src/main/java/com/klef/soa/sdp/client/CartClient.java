package com.klef.soa.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "CartService")
public interface CartClient {

    @GetMapping("/api/cart/user/{userId}")
    Object getCartByUserId(@PathVariable("userId") Long userId);
}