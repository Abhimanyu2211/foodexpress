package com.foodexpress.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * User Model - Represents a user in the FoodExpress system.
 *
 * @author TechNova Solutions Dev Team
 * @version 1.0
 */
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be 3-50 characters")
    @Column(nullable = false, unique = true)
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Column(nullable = false)
    private String password;

    @Column(length = 15)
    private String phone;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.CUSTOMER;

    @Column(name = "is_active")
    private boolean isActive = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * Tracks the last time this user logged in.
     * Added by Rahul (Login module) – Week 3.
     * Used by LoginService.updateLastLoginTime() to track user activity.
     */
    @Column(name = "last_login_time")
    private LocalDateTime lastLoginTime;

    /**
     * Stores the user's preferred restaurant for personalized recommendations.
     * Added by Aman (Search module) – Week 3.
     * Used by SearchService.getRecommendations() to suggest similar restaurants.
     *
     * MERGE CONFLICT RESOLVED: Both lastLoginTime (Rahul) and preferredRestaurant (Aman)
     * were added to the same region of this file on different branches.
     * Conflict resolved by keeping both fields.
     */
    @Column(name = "preferred_restaurant")
    private String preferredRestaurant;

    public enum Role {
        CUSTOMER, ADMIN, RESTAURANT_OWNER
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
