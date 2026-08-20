package com.foodexpress;

import com.foodexpress.service.OrderService;
import com.foodexpress.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * OrderServiceTest - Unit tests for order placement and management.
 *
 * @author Arjun (Bug Fixes & Integration)
 */
class OrderServiceTest {

    private OrderService orderService;
    private User testUser;
    private Restaurant testRestaurant;
    private Cart testCart;
    private MenuItem testMenuItem;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();

        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("test_customer");

        testRestaurant = new Restaurant();
        testRestaurant.setId(1L);
        testRestaurant.setName("Test Restaurant");

        testMenuItem = new MenuItem();
        testMenuItem.setId(1L);
        testMenuItem.setName("Burger");
        testMenuItem.setPrice(BigDecimal.valueOf(150.00));

        CartItem cartItem = new CartItem();
        cartItem.setMenuItem(testMenuItem);
        cartItem.setQuantity(2);

        testCart = new Cart();
        testCart.setUser(testUser);
        testCart.setCartItems(new ArrayList<>(List.of(cartItem)));
    }

    @Test
    @DisplayName("Should place order successfully from non-empty cart")
    void testPlaceOrderSuccess() {
        Order order = orderService.placeOrder(testUser, testRestaurant, testCart, "123 Main St");

        assertNotNull(order);
        assertEquals(Order.OrderStatus.PLACED, order.getStatus());
        assertEquals(BigDecimal.valueOf(300.00), order.getTotalAmount()); // 2 × 150
        assertEquals("123 Main St", order.getDeliveryAddress());
        assertEquals(testUser, order.getUser());
        assertEquals(testRestaurant, order.getRestaurant());
    }

    @Test
    @DisplayName("Should throw exception when cart is empty")
    void testPlaceOrderWithEmptyCart() {
        testCart.setCartItems(new ArrayList<>());
        assertThrows(IllegalStateException.class,
            () -> orderService.placeOrder(testUser, testRestaurant, testCart, "123 Main St")
        );
    }

    @Test
    @DisplayName("Should throw exception when delivery address is blank")
    void testPlaceOrderWithNoDeliveryAddress() {
        assertThrows(IllegalArgumentException.class,
            () -> orderService.placeOrder(testUser, testRestaurant, testCart, "")
        );
    }

    @Test
    @DisplayName("Should cancel order in PLACED status")
    void testCancelPlacedOrder() {
        Order order = orderService.placeOrder(testUser, testRestaurant, testCart, "123 Main St");
        orderService.cancelOrder(order);
        assertEquals(Order.OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    @DisplayName("Should throw exception when cancelling order in PREPARING status")
    void testCancelOrderInPreparingStatus() {
        Order order = orderService.placeOrder(testUser, testRestaurant, testCart, "123 Main St");
        order.setStatus(Order.OrderStatus.PREPARING);
        assertThrows(IllegalStateException.class, () -> orderService.cancelOrder(order));
    }

    @Test
    @DisplayName("Should return order with correct number of order items")
    void testOrderItemsCreated() {
        Order order = orderService.placeOrder(testUser, testRestaurant, testCart, "123 Main St");
        assertNotNull(order.getOrderItems());
        assertEquals(1, order.getOrderItems().size());
        assertEquals(2, order.getOrderItems().get(0).getQuantity());
    }
}
