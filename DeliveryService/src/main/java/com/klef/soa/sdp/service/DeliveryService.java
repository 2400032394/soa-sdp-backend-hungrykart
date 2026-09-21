package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Delivery;
import com.klef.soa.sdp.repository.DeliveryRepository;

@Service
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public DeliveryService(DeliveryRepository deliveryRepository) {
        this.deliveryRepository = deliveryRepository;
    }

    // Create delivery
    public Delivery createDelivery(Delivery delivery) {

        if (delivery.getDeliveryStatus() == null ||
                delivery.getDeliveryStatus().isEmpty()) {

            delivery.setDeliveryStatus("ASSIGNED");
        }

        return deliveryRepository.save(delivery);
    }

    // Get delivery by ID
    public Delivery getDeliveryById(Long deliveryId) {

        return deliveryRepository.findById(deliveryId)
                .orElseThrow(() ->
                    new RuntimeException("Delivery not found with ID: " + deliveryId));
    }

    // Get all deliveries
    public List<Delivery> getAllDeliveries() {

        return deliveryRepository.findAll();
    }

    // Get deliveries by order ID
    public List<Delivery> getDeliveriesByOrderId(Long orderId) {

        return deliveryRepository.findByOrderId(orderId);
    }

    // Get deliveries by status
    public List<Delivery> getDeliveriesByStatus(String status) {

        return deliveryRepository.findByDeliveryStatus(status);
    }

    // Update delivery status
    public Delivery updateDeliveryStatus(Long deliveryId, String status) {

        Delivery delivery = getDeliveryById(deliveryId);

        delivery.setDeliveryStatus(status);

        return deliveryRepository.save(delivery);
    }

    // Update delivery details
    public Delivery updateDelivery(Long deliveryId, Delivery updatedDelivery) {

        Delivery delivery = getDeliveryById(deliveryId);

        delivery.setPartnerName(updatedDelivery.getPartnerName());
        delivery.setPartnerPhone(updatedDelivery.getPartnerPhone());
        delivery.setDeliveryStatus(updatedDelivery.getDeliveryStatus());
        delivery.setEstimatedTime(updatedDelivery.getEstimatedTime());
        delivery.setDeliveryAddress(updatedDelivery.getDeliveryAddress());

        return deliveryRepository.save(delivery);
    }

    // Delete delivery
    public void deleteDelivery(Long deliveryId) {

        Delivery delivery = getDeliveryById(deliveryId);

        deliveryRepository.delete(delivery);
    }
}