package com.klef.soa.sdp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.klef.soa.sdp.client")
public class CartServiceApplication {


public static void main(String[] args) {
    SpringApplication.run(CartServiceApplication.class, args);
}


}
