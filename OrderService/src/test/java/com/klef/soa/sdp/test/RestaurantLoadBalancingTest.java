package com.klef.soa.sdp.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;

@SpringBootTest
public class RestaurantLoadBalancingTest {

    @Autowired
    private DiscoveryClient discoveryClient;

    @Autowired
    private LoadBalancerClient loadBalancerClient;

    @Test
    public void testRestaurantLoadBalancing() {

        // Step 1: Check registered instances

        var instances =
                discoveryClient.getInstances("RestaurantService");

        assertNotNull(instances);

        assertTrue(instances.size() >= 2,
                "Two Restaurant Service instances should be registered");

        System.out.println("Registered Restaurant Instances:");

        for (ServiceInstance instance : instances) {
            System.out.println(instance.getUri());
        }

        // Step 2: Test load balancing

        Set<Integer> ports = new HashSet<>();

        System.out.println("\nLoad Balancing Results:");

        for (int i = 1; i <= 10; i++) {

            ServiceInstance instance =
                    loadBalancerClient.choose("RestaurantService");

            assertNotNull(instance,
                    "Load balancer should select an instance");

            ports.add(instance.getPort());

            System.out.println(
                    "Request " + i +
                    " --> " + instance.getUri()
            );
        }

        // Step 3: Verify both instances received selections

        assertTrue(ports.contains(8002),
                "Instance 8002 should receive requests");

        assertTrue(ports.contains(8006),
                "Instance 8006 should receive requests");

        System.out.println("\nLOAD BALANCING TEST PASSED!");
    }
}