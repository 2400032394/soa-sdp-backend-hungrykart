package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.entity.Tracking;
import com.klef.soa.sdp.service.TrackingService;

@RestController
@RequestMapping("/api/tracking")
public class TrackingController {

    private final TrackingService trackingService;

    public TrackingController(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    // Create tracking
    @PostMapping
    public ResponseEntity<Tracking> createTracking(
            @RequestBody Tracking tracking) {

        Tracking savedTracking =
                trackingService.createTracking(tracking);

        return new ResponseEntity<>(
                savedTracking,
                HttpStatus.CREATED
        );
    }

    // Get all tracking records
    @GetMapping
    public ResponseEntity<List<Tracking>> getAllTracking() {

        return ResponseEntity.ok(
                trackingService.getAllTracking()
        );
    }

    // Get tracking by ID
    @GetMapping("/{trackingId}")
    public ResponseEntity<Tracking> getTrackingById(
            @PathVariable Long trackingId) {

        return ResponseEntity.ok(
                trackingService.getTrackingById(trackingId)
        );
    }

    // Get tracking by order ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<Tracking>> getTrackingByOrderId(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                trackingService.getTrackingByOrderId(orderId)
        );
    }

    // Update location
    @PutMapping("/order/{orderId}/location")
    public ResponseEntity<Tracking> updateLocation(
            @PathVariable Long orderId,
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam String currentLocation) {

        return ResponseEntity.ok(
                trackingService.updateLocation(
                        orderId,
                        latitude,
                        longitude,
                        currentLocation
                )
        );
    }

    // Update status
    @PutMapping("/order/{orderId}/status")
    public ResponseEntity<Tracking> updateStatus(
            @PathVariable Long orderId,
            @RequestParam String status) {

        return ResponseEntity.ok(
                trackingService.updateStatus(
                        orderId,
                        status
                )
        );
    }

    // Delete tracking
    @DeleteMapping("/{trackingId}")
    public ResponseEntity<String> deleteTracking(
            @PathVariable Long trackingId) {

        trackingService.deleteTracking(trackingId);

        return ResponseEntity.ok(
                "Tracking record deleted successfully"
        );
    }
}