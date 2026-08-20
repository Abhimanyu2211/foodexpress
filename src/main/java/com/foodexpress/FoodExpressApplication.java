package com.foodexpress;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * FoodExpress Application Entry Point
 * Developed by TechNova Solutions
 */
@SpringBootApplication
public class FoodExpressApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodExpressApplication.class, args);
        System.out.println("==============================================");
        System.out.println("  FoodExpress Application Started!");
        System.out.println("  Developed by TechNova Solutions");
        System.out.println("  Version: 1.0.0");
        System.out.println("==============================================");
    }
}
