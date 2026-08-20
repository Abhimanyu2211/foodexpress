package com.foodexpress.service;

import com.foodexpress.model.Cart;
import com.foodexpress.model.CartItem;
import com.foodexpress.model.MenuItem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * CartService - Manages shopping cart operations for FoodExpress.
 *
 * Features:
 * - Add items to cart (with duplicate prevention)
 * - Remove items from cart
 * - Update item quantities
 * - Clear entire cart
 * - Calculate total price with discounts
 * - Persist cart across sessions
 *
 * NOTE: Commit messages for this module were improved after Week 6 PM enforcement.
 *
 * @author Rohit (Shopping Cart Module)
 * @version 2.0 (meaningful commits enforced from Week 6)
 */
@Service
public class CartService {

    /**
     * Adds a menu item to the user's cart.
     * If the item already exists, increments the quantity instead of adding a duplicate.
     *
     * @param cart     the user's cart
     * @param menuItem the menu item to add
     * @param quantity the number of units to add
     */
    public void addItem(Cart cart, MenuItem menuItem, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        // Check if item already exists in cart (prevent duplicates)
        Optional<CartItem> existingItem = cart.getCartItems()
                .stream()
                .filter(item -> item.getMenuItem().getId().equals(menuItem.getId()))
                .findFirst();

        if (existingItem.isPresent()) {
            // Increment quantity instead of adding duplicate
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            System.out.println("Updated quantity for: " + menuItem.getName() + " → " + item.getQuantity());
        } else {
            // Add new cart item
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setMenuItem(menuItem);
            newItem.setQuantity(quantity);
            cart.getCartItems().add(newItem);
            System.out.println("Added to cart: " + menuItem.getName() + " × " + quantity);
        }
    }

    /**
     * Removes a specific item from the cart entirely.
     *
     * @param cart       the user's cart
     * @param menuItemId the ID of the menu item to remove
     */
    public void removeItem(Cart cart, Long menuItemId) {
        boolean removed = cart.getCartItems()
                .removeIf(item -> item.getMenuItem().getId().equals(menuItemId));

        if (!removed) {
            throw new RuntimeException("Item not found in cart: " + menuItemId);
        }
        System.out.println("Removed item from cart: " + menuItemId);
    }

    /**
     * Clears all items from the cart (e.g., after order placement).
     *
     * @param cart the cart to clear
     */
    public void clearCart(Cart cart) {
        int count = cart.getCartItems().size();
        cart.getCartItems().clear();
        System.out.println("Cart cleared. Removed " + count + " items.");
    }

    /**
     * Calculates the total price of all items in the cart.
     * Applies percentage-based discount if provided.
     *
     * FIX (Week 6 commit): Apply discount on original price, not discounted price.
     * Previously this caused double-discounting for users with promo codes.
     *
     * @param cart            the user's cart
     * @param discountPercent discount percentage (0-100), or 0 for no discount
     * @return the final total amount
     */
    public BigDecimal calculateTotal(Cart cart, double discountPercent) {
        if (cart.getCartItems() == null || cart.getCartItems().isEmpty()) {
            return BigDecimal.ZERO;
        }

        // Calculate base total first
        BigDecimal baseTotal = cart.getCartItems()
                .stream()
                .map(item -> item.getMenuItem().getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Apply discount on the BASE total (not recursively)
        if (discountPercent > 0 && discountPercent <= 100) {
            BigDecimal discountAmount = baseTotal.multiply(
                    BigDecimal.valueOf(discountPercent / 100.0));
            BigDecimal finalTotal = baseTotal.subtract(discountAmount);
            System.out.println("Cart total: " + baseTotal + " → After " + discountPercent + "% discount: " + finalTotal);
            return finalTotal;
        }

        System.out.println("Cart total: " + baseTotal);
        return baseTotal;
    }

    /**
     * Returns the total number of items (units) in the cart.
     *
     * @param cart the user's cart
     * @return total item count
     */
    public int getItemCount(Cart cart) {
        if (cart.getCartItems() == null) return 0;
        return cart.getCartItems()
                .stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
}
