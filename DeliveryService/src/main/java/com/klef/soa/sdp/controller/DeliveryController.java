package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.entity.Delivery;
import com.klef.soa.sdp.service.DeliveryService;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    // Create delivery
    @PostMapping
    public ResponseEntity<Delivery> createDelivery(
            @RequestBody Delivery delivery) {

        Delivery savedDelivery =
                deliveryService.createDelivery(delivery);

        return new ResponseEntity<>(
                savedDelivery,
                HttpStatus.CREATED
        );
    }

    // Get all deliveries
    @GetMapping
    public ResponseEntity<List<Delivery>> getAllDeliveries() {

        return ResponseEntity.ok(
                deliveryService.getAllDeliveries()
        );
    }

    // Get delivery by ID
    @GetMapping("/{deliveryId}")
    public ResponseEntity<Delivery> getDeliveryById(
            @PathVariable Long deliveryId) {

        return ResponseEntity.ok(
                deliveryService.getDeliveryById(deliveryId)
        );
    }

    // Get deliveries by order ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<Delivery>> getDeliveriesByOrderId(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                deliveryService.getDeliveriesByOrderId(orderId)
        );
    }

    // Get deliveries by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Delivery>> getDeliveriesByStatus(
            @PathVariable String status) {

        return ResponseEntity.ok(
                deliveryService.getDeliveriesByStatus(status)
        );
    }

    // Update complete delivery
    @PutMapping("/{deliveryId}")
    public ResponseEntity<Delivery> updateDelivery(
            @PathVariable Long deliveryId,
            @RequestBody Delivery delivery) {

        return ResponseEntity.ok(
                deliveryService.updateDelivery(
                        deliveryId,
                        delivery
                )
        );
    }

    // Update delivery status
    @PutMapping("/{deliveryId}/status")
    public ResponseEntity<Delivery> updateDeliveryStatus(
            @PathVariable Long deliveryId,
            @RequestParam String status) {

        return ResponseEntity.ok(
                deliveryService.updateDeliveryStatus(
                        deliveryId,
                        status
                )
        );
    }

    // Delete delivery
    @DeleteMapping("/{deliveryId}")
    public ResponseEntity<String> deleteDelivery(
            @PathVariable Long deliveryId) {

        deliveryService.deleteDelivery(deliveryId);

        return ResponseEntity.ok(
                "Delivery deleted successfully"
        );
    }
}