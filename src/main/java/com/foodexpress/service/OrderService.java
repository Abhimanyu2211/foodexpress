package com.foodexpress.service;

import com.foodexpress.model.Order;
import com.foodexpress.model.User;
import com.foodexpress.model.Restaurant;
import com.foodexpress.model.Cart;
import com.foodexpress.model.CartItem;
import com.foodexpress.model.OrderItem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * OrderService - Manages the order lifecycle in FoodExpress.
 *
 * Orchestrates:
 * 1. Order placement (from cart)
 * 2. Order confirmation by restaurant
 * 3. Order cancellation
 * 4. Order history retrieval
 *
 * @author Arjun (Bug Fixes & Integration)
 * @version 1.0
 */
@Service
public class OrderService {

    /**
     * Places a new order from the user's cart.
     * Validates cart is not empty, calculates total, creates order items.
     *
     * @param user             the customer placing the order
     * @param restaurant       the restaurant to order from
     * @param cart             the user's cart (must not be empty)
     * @param deliveryAddress  the delivery address
     * @return the newly created Order
     */
    public Order placeOrder(User user, Restaurant restaurant,
                            Cart cart, String deliveryAddress) {
        if (cart.getCartItems() == null || cart.getCartItems().isEmpty()) {
            throw new IllegalStateException("Cannot place order with empty cart");
        }
        if (deliveryAddress == null || deliveryAddress.isBlank()) {
            throw new IllegalArgumentException("Delivery address is required");
        }

        // Calculate total
        BigDecimal total = cart.getCartItems().stream()
                .map(item -> item.getMenuItem().getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Create order
        Order order = new Order();
        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setTotalAmount(total);
        order.setDeliveryAddress(deliveryAddress);
        order.setStatus(Order.OrderStatus.PLACED);

        // Convert cart items to order items
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getCartItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setMenuItem(cartItem.getMenuItem());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(cartItem.getMenuItem().getPrice());
            orderItems.add(orderItem);
        }
        order.setOrderItems(orderItems);

        System.out.println("Order placed: User=" + user.getUsername()
                + " | Restaurant=" + restaurant.getName()
                + " | Total=₹" + total);
        return order;
    }

    /**
     * Cancels an order (only allowed in PLACED or CONFIRMED status).
     *
     * @param order the order to cancel
     */
    public void cancelOrder(Order order) {
        if (order.getStatus() == Order.OrderStatus.PREPARING
                || order.getStatus() == Order.OrderStatus.OUT_FOR_DELIVERY
                || order.getStatus() == Order.OrderStatus.DELIVERED) {
            throw new IllegalStateException(
                "Cannot cancel order in status: " + order.getStatus());
        }
        order.setStatus(Order.OrderStatus.CANCELLED);
        System.out.println("Order cancelled: " + order.getId());
    }

    /**
     * Retrieves order history for a user.
     *
     * @param userId the user's ID
     * @return list of orders sorted by date descending
     */
    public List<Order> getOrderHistory(Long userId) {
        System.out.println("Fetching order history for user: " + userId);
        // In production: return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
        return new ArrayList<>();
    }
}
