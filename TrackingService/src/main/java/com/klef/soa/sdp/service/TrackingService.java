package com.klef.soa.sdp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Tracking;
import com.klef.soa.sdp.repository.TrackingRepository;

@Service
public class TrackingService {

    private final TrackingRepository trackingRepository;

    public TrackingService(TrackingRepository trackingRepository) {
        this.trackingRepository = trackingRepository;
    }

    // Create tracking
    public Tracking createTracking(Tracking tracking) {

        if (tracking.getStatus() == null ||
                tracking.getStatus().isEmpty()) {

            tracking.setStatus("ORDER_PLACED");
        }

        tracking.setUpdatedAt(LocalDateTime.now());

        return trackingRepository.save(tracking);
    }

    // Get tracking by ID
    public Tracking getTrackingById(Long trackingId) {

        return trackingRepository.findById(trackingId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Tracking not found with ID: " + trackingId
                    )
                );
    }

    // Get all tracking records
    public List<Tracking> getAllTracking() {

        return trackingRepository.findAll();
    }

    // Get tracking by order ID
    public List<Tracking> getTrackingByOrderId(Long orderId) {

        return trackingRepository.findByOrderId(orderId);
    }

    // Update location
    public Tracking updateLocation(
            Long orderId,
            Double latitude,
            Double longitude,
            String currentLocation) {

        List<Tracking> records =
                trackingRepository.findByOrderId(orderId);

        Tracking tracking;

        if (records.isEmpty()) {

            tracking = new Tracking();
            tracking.setOrderId(orderId);
            tracking.setStatus("IN_TRANSIT");

        } else {

            tracking = records.get(records.size() - 1);
        }

        tracking.setLatitude(latitude);
        tracking.setLongitude(longitude);
        tracking.setCurrentLocation(currentLocation);
        tracking.setUpdatedAt(LocalDateTime.now());

        return trackingRepository.save(tracking);
    }

    // Update status
    public Tracking updateStatus(Long orderId, String status) {

        List<Tracking> records =
                trackingRepository.findByOrderId(orderId);

        if (records.isEmpty()) {
            throw new RuntimeException(
                "Tracking record not found for order ID: " + orderId
            );
        }

        Tracking tracking = records.get(records.size() - 1);

        tracking.setStatus(status);
        tracking.setUpdatedAt(LocalDateTime.now());

        return trackingRepository.save(tracking);
    }

    // Delete tracking
    public void deleteTracking(Long trackingId) {

        Tracking tracking = getTrackingById(trackingId);

        trackingRepository.delete(tracking);
    }
}