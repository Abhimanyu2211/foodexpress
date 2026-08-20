package com.foodexpress;

import com.foodexpress.service.CartService;
import com.foodexpress.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.math.BigDecimal;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * CartServiceTest - Unit tests for shopping cart operations.
 *
 * NOTE: Commit messages for this test class follow the convention
 * enforced by the Project Manager in Week 6.
 *
 * @author Rohit (Shopping Cart Module)
 */
class CartServiceTest {

    private CartService cartService;
    private Cart cart;
    private MenuItem item1;
    private MenuItem item2;

    @BeforeEach
    void setUp() {
        cartService = new CartService();

        User user = new User();
        user.setUsername("rohit_test");

        cart = new Cart();
        cart.setUser(user);
        cart.setCartItems(new ArrayList<>());

        item1 = new MenuItem();
        item1.setId(1L);
        item1.setName("Paneer Butter Masala");
        item1.setPrice(BigDecimal.valueOf(280.00));

        item2 = new MenuItem();
        item2.setId(2L);
        item2.setName("Garlic Naan");
        item2.setPrice(BigDecimal.valueOf(60.00));
    }

    @Test
    @DisplayName("Should add new item to empty cart")
    void testAddItemToEmptyCart() {
        cartService.addItem(cart, item1, 2);
        assertEquals(1, cart.getCartItems().size());
        assertEquals(2, cart.getCartItems().get(0).getQuantity());
    }

    @Test
    @DisplayName("Should increment quantity when same item added twice")
    void testAddDuplicateItemIncrementsQuantity() {
        cartService.addItem(cart, item1, 1);
        cartService.addItem(cart, item1, 2);

        // Should have only 1 cart item entry with quantity 3
        assertEquals(1, cart.getCartItems().size(), "Should not create duplicate cart items");
        assertEquals(3, cart.getCartItems().get(0).getQuantity(), "Quantity should be summed");
    }

    @Test
    @DisplayName("Should throw exception when quantity is zero or negative")
    void testAddItemWithInvalidQuantity() {
        assertThrows(IllegalArgumentException.class,
            () -> cartService.addItem(cart, item1, 0)
        );
        assertThrows(IllegalArgumentException.class,
            () -> cartService.addItem(cart, item1, -1)
        );
    }

    @Test
    @DisplayName("Should remove item from cart")
    void testRemoveItem() {
        cartService.addItem(cart, item1, 1);
        cartService.addItem(cart, item2, 2);
        assertEquals(2, cart.getCartItems().size());

        cartService.removeItem(cart, item1.getId());
        assertEquals(1, cart.getCartItems().size());
        assertEquals("Garlic Naan", cart.getCartItems().get(0).getMenuItem().getName());
    }

    @Test
    @DisplayName("Should clear all items from cart")
    void testClearCart() {
        cartService.addItem(cart, item1, 2);
        cartService.addItem(cart, item2, 3);
        assertEquals(2, cart.getCartItems().size());

        cartService.clearCart(cart);
        assertEquals(0, cart.getCartItems().size());
    }

    @Test
    @DisplayName("Should calculate correct total without discount")
    void testCalculateTotalNoDiscount() {
        cartService.addItem(cart, item1, 2); // 2 × 280 = 560
        cartService.addItem(cart, item2, 3); // 3 × 60  = 180

        BigDecimal total = cartService.calculateTotal(cart, 0);
        assertEquals(BigDecimal.valueOf(740.0), total.setScale(1, java.math.RoundingMode.HALF_UP));
    }

    @Test
    @DisplayName("Should apply discount correctly on base total (not double-discounted)")
    void testCalculateTotalWithDiscount() {
        cartService.addItem(cart, item1, 1); // 280
        BigDecimal totalWithDiscount = cartService.calculateTotal(cart, 10); // 10% off
        assertEquals(0, BigDecimal.valueOf(252.0).compareTo(totalWithDiscount),
            "10% discount on 280 should be 252");
    }

    @Test
    @DisplayName("Should return zero total for empty cart")
    void testCalculateTotalEmptyCart() {
        BigDecimal total = cartService.calculateTotal(cart, 0);
        assertEquals(BigDecimal.ZERO, total);
    }

    @Test
    @DisplayName("Should count total item units correctly")
    void testGetItemCount() {
        cartService.addItem(cart, item1, 3);
        cartService.addItem(cart, item2, 5);
        assertEquals(8, cartService.getItemCount(cart));
    }
}
