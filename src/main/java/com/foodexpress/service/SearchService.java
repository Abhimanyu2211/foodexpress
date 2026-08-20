package com.foodexpress.service;

import com.foodexpress.model.Restaurant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * SearchService - Handles restaurant search functionality for FoodExpress.
 *
 * Supports:
 * - Search by restaurant name
 * - Filter by cuisine type
 * - Filter by city
 * - Sort by rating
 * - Track user's preferred restaurant (added in Week 3 conflict resolution)
 *
 * @author Aman (Restaurant Search Module)
 * @version 1.1 (updated after Week 3 merge conflict resolution)
 */
@Service
public class SearchService {

    /**
     * Searches for restaurants based on a query string.
     * Matches against restaurant name, cuisine type, and description.
     *
     * @param query the search keyword
     * @return list of matching restaurants
     */
    public List<Restaurant> searchRestaurants(String query) {
        if (query == null || query.isBlank()) {
            throw new IllegalArgumentException("Search query cannot be empty");
        }

        String normalizedQuery = query.toLowerCase().trim();
        System.out.println("Searching restaurants for: " + normalizedQuery);

        // In production: return restaurantRepository.searchByNameOrCuisine(query);
        return new ArrayList<>(); // Placeholder
    }

    /**
     * Filters restaurants by city.
     *
     * @param city the city name to filter by
     * @return restaurants in the specified city
     */
    public List<Restaurant> filterByCity(String city) {
        System.out.println("Filtering restaurants in city: " + city);
        // In production: return restaurantRepository.findByCity(city);
        return new ArrayList<>();
    }

    /**
     * Filters restaurants by cuisine type.
     *
     * @param cuisineType the type of cuisine (e.g., "Indian", "Chinese", "Italian")
     * @return restaurants serving the specified cuisine
     */
    public List<Restaurant> filterByCuisine(String cuisineType) {
        System.out.println("Filtering restaurants by cuisine: " + cuisineType);
        // In production: return restaurantRepository.findByCuisineType(cuisineType);
        return new ArrayList<>();
    }

    /**
     * Returns top-rated restaurants sorted by rating descending.
     *
     * @param limit maximum number of restaurants to return
     * @return list of top-rated restaurants
     */
    public List<Restaurant> getTopRated(int limit) {
        System.out.println("Fetching top " + limit + " rated restaurants");
        // In production: return restaurantRepository.findTopRated(PageRequest.of(0, limit));
        return new ArrayList<>();
    }

    /**
     * Saves the preferred restaurant for a user.
     * Added during Week 3 merge conflict resolution (Aman's feature).
     *
     * @param userId       the user's ID
     * @param restaurantId the ID of the preferred restaurant
     */
    public void savePreferredRestaurant(Long userId, Long restaurantId) {
        System.out.println("Saving preferred restaurant " + restaurantId + " for user " + userId);
        // In production: update user.preferredRestaurant field in database
    }

    /**
     * Returns personalized restaurant recommendations based on user's preferred restaurant.
     * Uses the preferredRestaurant field added to User model during Week 3 conflict resolution.
     *
     * @param preferredRestaurantName the user's preferred restaurant name
     * @return list of similar restaurants
     */
    public List<Restaurant> getRecommendations(String preferredRestaurantName) {
        System.out.println("Generating recommendations based on preference: " + preferredRestaurantName);
        // In production: find restaurants with similar cuisine type
        return new ArrayList<>();
    }
}
