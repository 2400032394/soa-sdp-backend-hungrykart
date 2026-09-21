package com.klef.soa.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MenuService")
public interface MenuClient {

    @GetMapping("/api/menu/{id}")
    Object getMenuById(@PathVariable("id") Long id);
}