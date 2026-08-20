package com.foodexpress.controller;

import com.foodexpress.service.SearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

/**
 * SearchController - REST API for restaurant search functionality.
 *
 * @author Aman (Restaurant Search Module)
 */
@RestController
@RequestMapping("/search")
@CrossOrigin(origins = "*")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/restaurants")
    public ResponseEntity<?> search(@RequestParam String q) {
        return ResponseEntity.ok(Map.of(
                "query", q,
                "results", searchService.searchRestaurants(q)
        ));
    }

    @GetMapping("/restaurants/city/{city}")
    public ResponseEntity<?> filterByCity(@PathVariable String city) {
        return ResponseEntity.ok(searchService.filterByCity(city));
    }

    @GetMapping("/restaurants/cuisine/{cuisineType}")
    public ResponseEntity<?> filterByCuisine(@PathVariable String cuisineType) {
        return ResponseEntity.ok(searchService.filterByCuisine(cuisineType));
    }

    @GetMapping("/restaurants/top-rated")
    public ResponseEntity<?> getTopRated(@RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(searchService.getTopRated(limit));
    }
}
