package com.foodexpress.service;

import com.foodexpress.model.DeliveryTracking;
import com.foodexpress.model.Order;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * OrderTrackingService - Real-time order tracking for FoodExpress.
 *
 * Provides:
 * - Live delivery status updates
 * - Estimated delivery time calculations
 * - Delivery partner assignment
 * - Location tracking
 *
 * @author Karan (Order Tracking Module)
 * @version 1.0
 */
@Service
public class OrderTrackingService {

    /**
     * Creates a new delivery tracking record when an order is confirmed.
     *
     * @param order the confirmed order
     * @return a new DeliveryTracking entity
     */
    public DeliveryTracking createTracking(Order order) {
        DeliveryTracking tracking = new DeliveryTracking();
        tracking.setOrder(order);
        tracking.setStatus("ORDER_PLACED");
        tracking.setCurrentLocation("Restaurant");
        tracking.setEstimatedDeliveryTime(LocalDateTime.now().plusMinutes(45));

        System.out.println("Tracking created for order: " + order.getId());
        return tracking;
    }

    /**
     * Updates the delivery status and location.
     *
     * @param tracking        the tracking record to update
     * @param newStatus       the new delivery status
     * @param currentLocation the current delivery partner location
     * @return updated tracking record
     */
    public DeliveryTracking updateStatus(DeliveryTracking tracking,
                                         String newStatus,
                                         String currentLocation) {
        String previousStatus = tracking.getStatus();
        tracking.setStatus(newStatus);
        tracking.setCurrentLocation(currentLocation);

        System.out.println("Order " + tracking.getOrder().getId()
                + " status: " + previousStatus + " → " + newStatus
                + " | Location: " + currentLocation);

        return tracking;
    }

    /**
     * Assigns a delivery partner to the order.
     *
     * @param tracking            the tracking record
     * @param deliveryPartnerName the name of the assigned delivery partner
     * @return updated tracking record
     */
    public DeliveryTracking assignDeliveryPartner(DeliveryTracking tracking,
                                                   String deliveryPartnerName) {
        tracking.setDeliveryPartnerName(deliveryPartnerName);
        tracking.setStatus("OUT_FOR_DELIVERY");
        System.out.println("Delivery partner assigned: " + deliveryPartnerName
                + " for order: " + tracking.getOrder().getId());
        return tracking;
    }

    /**
     * Marks an order as delivered.
     *
     * @param tracking the tracking record
     * @param order    the order to mark as delivered
     */
    public void markDelivered(DeliveryTracking tracking, Order order) {
        tracking.setStatus("DELIVERED");
        tracking.setCurrentLocation("Customer's address");
        order.setStatus(Order.OrderStatus.DELIVERED);
        System.out.println("Order " + order.getId() + " marked as DELIVERED");
    }

    /**
     * Calculates the estimated delivery time based on distance.
     *
     * @param distanceKm distance from restaurant to customer in km
     * @return estimated delivery time in minutes
     */
    public int calculateEstimatedDelivery(double distanceKm) {
        // Base time: 15 minutes (preparation) + 3 minutes per km
        int estimatedMinutes = 15 + (int) Math.ceil(distanceKm * 3);
        System.out.println("Estimated delivery time: " + estimatedMinutes + " minutes for " + distanceKm + "km");
        return estimatedMinutes;
    }
}
