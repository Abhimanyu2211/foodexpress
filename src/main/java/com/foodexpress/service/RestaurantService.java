package com.foodexpress.service;

import com.foodexpress.model.Restaurant;
import com.foodexpress.model.MenuItem;
import com.foodexpress.model.User;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * RestaurantService - Manages restaurant and menu operations for FoodExpress.
 *
 * Features:
 * - Register new restaurant partners
 * - Update restaurant details
 * - Manage menu items (add, update, remove)
 * - Enable/disable restaurants
 * - Handle restaurant ratings
 *
 * @author Neha (Restaurant Management Module)
 * @version 1.0
 */
@Service
public class RestaurantService {

    /**
     * Registers a new restaurant partner on FoodExpress.
     *
     * @param name        restaurant name
     * @param cuisineType type of cuisine served
     * @param address     restaurant address
     * @param city        city where restaurant is located
     * @param owner       the restaurant owner (User)
     * @return newly created Restaurant
     */
    public Restaurant registerRestaurant(String name, String cuisineType,
                                          String address, String city, User owner) {
        // Validate inputs
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Restaurant name is required");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Restaurant address is required");
        }

        Restaurant restaurant = new Restaurant();
        restaurant.setName(name);
        restaurant.setCuisineType(cuisineType);
        restaurant.setAddress(address);
        restaurant.setCity(city);
        restaurant.setOwner(owner);
        restaurant.setActive(true);
        restaurant.setRating(BigDecimal.ZERO);

        System.out.println("New restaurant registered: " + name + " in " + city);
        // In production: return restaurantRepository.save(restaurant);
        return restaurant;
    }

    /**
     * Adds a new menu item to a restaurant.
     *
     * @param restaurant  the restaurant to add the item to
     * @param name        item name
     * @param description item description
     * @param price       item price
     * @param category    food category (e.g., Starters, Main Course, Desserts)
     * @return newly created MenuItem
     */
    public MenuItem addMenuItem(Restaurant restaurant, String name, String description,
                                 BigDecimal price, String category) {
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Item price must be greater than zero");
        }

        MenuItem menuItem = new MenuItem();
        menuItem.setRestaurant(restaurant);
        menuItem.setName(name);
        menuItem.setDescription(description);
        menuItem.setPrice(price);
        menuItem.setCategory(category);
        menuItem.setAvailable(true);

        System.out.println("Menu item added: " + name + " @ ₹" + price + " | Category: " + category);
        return menuItem;
    }

    /**
     * Updates the availability of a menu item.
     *
     * @param menuItem    the item to update
     * @param isAvailable true if item is available, false if temporarily unavailable
     */
    public void updateMenuItemAvailability(MenuItem menuItem, boolean isAvailable) {
        menuItem.setAvailable(isAvailable);
        System.out.println("Menu item '" + menuItem.getName() + "' availability: " + isAvailable);
    }

    /**
     * Updates the restaurant's overall rating based on new customer reviews.
     *
     * @param restaurant the restaurant to rate
     * @param newRating  the new rating (1-5)
     * @param totalReviews total number of reviews (used for weighted average)
     */
    public void updateRating(Restaurant restaurant, double newRating, int totalReviews) {
        if (newRating < 1.0 || newRating > 5.0) {
            throw new IllegalArgumentException("Rating must be between 1.0 and 5.0");
        }

        // Weighted average calculation
        BigDecimal currentRating = restaurant.getRating();
        BigDecimal updatedRating = currentRating
                .multiply(BigDecimal.valueOf(totalReviews - 1))
                .add(BigDecimal.valueOf(newRating))
                .divide(BigDecimal.valueOf(totalReviews), 2, java.math.RoundingMode.HALF_UP);

        restaurant.setRating(updatedRating);
        System.out.println("Restaurant '" + restaurant.getName()
                + "' rating updated to: " + updatedRating);
    }

    /**
     * Deactivates a restaurant (soft delete – doesn't remove from DB).
     *
     * @param restaurant the restaurant to deactivate
     */
    public void deactivateRestaurant(Restaurant restaurant) {
        restaurant.setActive(false);
        System.out.println("Restaurant deactivated: " + restaurant.getName());
    }

    /**
     * Returns all menu items for a given restaurant.
     *
     * @param restaurantId the restaurant's ID
     * @return list of available menu items
     */
    public List<MenuItem> getMenu(Long restaurantId) {
        System.out.println("Fetching menu for restaurant: " + restaurantId);
        // In production: return menuItemRepository.findByRestaurantIdAndIsAvailableTrue(restaurantId);
        return new ArrayList<>();
    }
}
