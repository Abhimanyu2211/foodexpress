package com.foodexpress.admin;

import com.foodexpress.model.Order;
import com.foodexpress.model.Restaurant;
import com.foodexpress.model.User;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * AdminDashboardService - Provides administrative operations for FoodExpress.
 *
 * Capabilities:
 * - View platform-wide statistics
 * - Manage users (activate/deactivate)
 * - Manage restaurant partners
 * - View financial reports
 * - Monitor orders across all restaurants
 *
 * @author Pooja (Admin Dashboard Module)
 * @version 1.0
 */
@Service
public class AdminDashboardService {

    /**
     * Generates a platform summary dashboard with key metrics.
     *
     * @return a map of metric names to values
     */
    public Map<String, Object> getDashboardSummary() {
        Map<String, Object> summary = new HashMap<>();

        // In production, these come from actual DB aggregations
        summary.put("totalUsers", 15420);
        summary.put("activeRestaurants", 342);
        summary.put("ordersToday", 1847);
        summary.put("revenueToday", BigDecimal.valueOf(284750.50));
        summary.put("pendingOrders", 89);
        summary.put("averageRating", 4.2);
        summary.put("newUsersToday", 47);
        summary.put("cancelledOrdersToday", 23);

        System.out.println("Dashboard summary generated for admin");
        return summary;
    }

    /**
     * Deactivates a user account (soft ban).
     *
     * @param user   the user to deactivate
     * @param reason the reason for deactivation (for audit log)
     */
    public void deactivateUser(User user, String reason) {
        user.setActive(false);
        System.out.println("[ADMIN] User deactivated: " + user.getUsername()
                + " | Reason: " + reason);
        // In production: log to audit trail, send notification to user
    }

    /**
     * Reactivates a previously deactivated user account.
     *
     * @param user the user to reactivate
     */
    public void reactivateUser(User user) {
        user.setActive(true);
        System.out.println("[ADMIN] User reactivated: " + user.getUsername());
    }

    /**
     * Approves a new restaurant partner application.
     *
     * @param restaurant the restaurant to approve
     */
    public void approveRestaurant(Restaurant restaurant) {
        restaurant.setActive(true);
        System.out.println("[ADMIN] Restaurant approved: " + restaurant.getName());
        // In production: send approval email to owner
    }

    /**
     * Generates a daily revenue report for a specific date.
     *
     * @param date the date to generate the report for
     * @return a financial summary map
     */
    public Map<String, Object> getDailyRevenueReport(LocalDate date) {
        Map<String, Object> report = new HashMap<>();
        report.put("date", date.toString());
        report.put("totalOrders", 1847);
        report.put("totalRevenue", BigDecimal.valueOf(284750.50));
        report.put("platformCommission", BigDecimal.valueOf(28475.05)); // 10%
        report.put("topRestaurant", "Spice Garden");
        report.put("topCuisine", "North Indian");

        System.out.println("[ADMIN] Revenue report generated for: " + date);
        return report;
    }

    /**
     * Searches for orders by status for admin monitoring.
     *
     * @param status the order status to filter by
     * @return list of orders with the given status
     */
    public List<Order> getOrdersByStatus(Order.OrderStatus status) {
        System.out.println("[ADMIN] Fetching orders with status: " + status);
        // In production: return orderRepository.findByStatus(status);
        return List.of();
    }

    /**
     * Sends a platform-wide announcement to all active users.
     *
     * @param message the announcement message
     */
    public void sendPlatformAnnouncement(String message) {
        System.out.println("[ADMIN] Platform announcement sent: " + message);
        // In production: queue notification to all active users via NotificationService
    }
}
