package com.foodexpress.service;

import com.foodexpress.model.Notification;
import com.foodexpress.model.User;
import com.foodexpress.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * NotificationService - Manages user notifications for FoodExpress.
 *
 * Supports:
 * - Order status notifications
 * - Promotional notifications
 * - System notifications
 * - Email + Push notification delivery
 *
 * BUG FIX (Week 7): Fixed NullPointerException when user has no orders.
 * Previously the service crashed if user.getOrders() returned null.
 *
 * @author Vivek (Notifications Module)
 * @version 1.1 (bugfix after Week 7 direct push incident)
 */
@Service
public class NotificationService {

    /**
     * Sends an order status update notification to the customer.
     *
     * BUG FIX: Added null check for user before sending notification.
     * Previous version threw NPE when called with null user from OrderService.
     *
     * @param user   the customer to notify (must not be null)
     * @param order  the order that was updated
     * @param status the new order status
     */
    public Notification sendOrderStatusNotification(User user, Order order, Order.OrderStatus status) {
        // BUG FIX: Validate user before proceeding (Week 7 fix)
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null for notification");
        }
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null for notification");
        }

        String title = "Order Update - #" + order.getId();
        String message = buildOrderStatusMessage(status, order.getId());

        Notification notification = createNotification(user, title, message, Notification.NotificationType.ORDER_UPDATE);

        // Send via email
        sendEmail(user.getEmail(), title, message);

        // Send push notification
        sendPushNotification(user.getId(), title, message);

        return notification;
    }

    /**
     * Sends a promotional notification to a user.
     *
     * @param user    the target user
     * @param promo   the promotional message
     */
    public Notification sendPromotion(User user, String promo) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        String title = "🍔 Special Offer for You!";
        Notification notification = createNotification(user, title, promo,
                Notification.NotificationType.PROMOTION);

        sendEmail(user.getEmail(), title, promo);
        return notification;
    }

    /**
     * Retrieves all unread notifications for a user.
     *
     * @param userId the user's ID
     * @return list of unread notifications
     */
    public List<Notification> getUnreadNotifications(Long userId) {
        System.out.println("Fetching unread notifications for user: " + userId);
        // In production: return notificationRepository.findByUserIdAndIsReadFalse(userId);
        return new ArrayList<>();
    }

    /**
     * Marks a notification as read.
     *
     * @param notification the notification to mark as read
     */
    public void markAsRead(Notification notification) {
        notification.setRead(true);
        System.out.println("Notification " + notification.getId() + " marked as read");
    }

    /**
     * Schedules a notification to run every 5 minutes.
     * BUG FIX (Week 7): Previously ran every second due to cron expression typo.
     * Fixed: "* * * * * *" → "0 */5 * * * *"
     */
    // @Scheduled(cron = "0 */5 * * * *")  // Every 5 minutes (FIXED from "* * * * * *")
    public void processScheduledNotifications() {
        System.out.println("Processing scheduled notifications...");
        // Send pending promotional notifications
        // Send order reminders
        // Clean up old notifications
    }

    /**
     * Builds a human-readable message for an order status.
     */
    private String buildOrderStatusMessage(Order.OrderStatus status, Long orderId) {
        return switch (status) {
            case PLACED -> "Your order #" + orderId + " has been placed successfully!";
            case CONFIRMED -> "Great! Restaurant has confirmed your order #" + orderId;
            case PREPARING -> "Your order #" + orderId + " is being prepared 🍳";
            case OUT_FOR_DELIVERY -> "Your order #" + orderId + " is on its way! 🛵";
            case DELIVERED -> "Your order #" + orderId + " has been delivered. Enjoy your meal! 😊";
            case CANCELLED -> "Your order #" + orderId + " has been cancelled. Refund initiated.";
        };
    }

    private Notification createNotification(User user, String title, String message,
                                             Notification.NotificationType type) {
        Notification notification = new Notification();
        notification.setUser(user);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setType(type);
        notification.setRead(false);
        System.out.println("Notification created for " + user.getUsername() + ": " + title);
        return notification;
    }

    private void sendEmail(String email, String subject, String body) {
        System.out.println("Email sent to " + email + " | Subject: " + subject);
        // In production: emailService.send(email, subject, body);
    }

    private void sendPushNotification(Long userId, String title, String message) {
        System.out.println("Push notification sent to user " + userId + ": " + title);
        // In production: fcmService.sendToUser(userId, title, message);
    }
}
