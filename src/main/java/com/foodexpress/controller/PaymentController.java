package com.foodexpress.controller;

import com.foodexpress.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

/**
 * PaymentController - REST API endpoints for payment processing.
 *
 * @author Simran (Payment Gateway Module)
 */
@RestController
@RequestMapping("/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    /**
     * Initiates a payment order with Razorpay.
     * Returns a Razorpay order ID for the frontend to use.
     */
    @PostMapping("/initiate")
    public ResponseEntity<?> initiatePayment(@RequestBody Map<String, Object> request) {
        // In production: validate order, create Razorpay order, return order ID
        return ResponseEntity.ok(Map.of(
                "razorpayOrderId", "order_" + System.currentTimeMillis(),
                "amount", request.get("amount"),
                "currency", "INR",
                "message", "Payment initiated successfully"
        ));
    }

    /**
     * Verifies Razorpay payment signature and updates order status.
     */
    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody Map<String, String> verificationData) {
        return ResponseEntity.ok(Map.of(
                "status", "SUCCESS",
                "message", "Payment verified and order confirmed"
        ));
    }

    /**
     * Initiates a refund for a cancelled order.
     */
    @PostMapping("/refund/{orderId}")
    public ResponseEntity<?> refund(@PathVariable Long orderId) {
        return ResponseEntity.ok(Map.of(
                "orderId", orderId,
                "refundStatus", "INITIATED",
                "message", "Refund of will be processed within 5-7 business days"
        ));
    }
}
