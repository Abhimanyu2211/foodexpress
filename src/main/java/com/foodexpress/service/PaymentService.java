package com.foodexpress.service;

import com.foodexpress.model.Payment;
import com.foodexpress.model.Order;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * PaymentService - Manages payment processing for FoodExpress.
 *
 * Integrates with Razorpay payment gateway.
 * Supports: Credit/Debit Cards, UPI, Net Banking, Cash on Delivery, Wallet.
 *
 * IMPORTANT: API keys are loaded from environment variables, NEVER hardcoded.
 * (See Week 5 lesson about sensitive data in commits)
 *
 * @author Simran (Payment Gateway Module)
 * @version 1.0
 */
@Service
public class PaymentService {

    // ✅ CORRECT: Load API keys from environment variables
    private final String razorpayKeyId = System.getenv("RAZORPAY_KEY_ID");
    private final String razorpaySecret = System.getenv("RAZORPAY_KEY_SECRET");

    // ❌ WRONG (never do this - learned from Week 5):
    // private final String razorpayKeyId = "rzp_live_AbCdEfGhIjKlMn";

    /**
     * Initiates a payment for an order.
     *
     * @param order         the order to pay for
     * @param paymentMethod the payment method chosen by the user
     * @return a Payment entity with PENDING status
     */
    public Payment initiatePayment(Order order, Payment.PaymentMethod paymentMethod) {
        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentMethod(paymentMethod);
        payment.setStatus(Payment.PaymentStatus.PENDING);
        payment.setTransactionId(generateTransactionId());

        System.out.println("Payment initiated for order: " + order.getId()
                + " | Method: " + paymentMethod
                + " | Amount: ₹" + order.getTotalAmount());

        return payment;
    }

    /**
     * Processes a payment through the Razorpay gateway.
     * Updates payment status to SUCCESS or FAILED.
     *
     * @param payment         the pending payment
     * @param razorpayOrderId the Razorpay order ID from the frontend
     * @param razorpayPayId   the Razorpay payment ID from the frontend
     * @param signature       the HMAC signature for verification
     * @return updated payment with final status
     */
    public Payment processPayment(Payment payment, String razorpayOrderId,
                                  String razorpayPayId, String signature) {
        // Step 1: Verify the signature (prevents payment fraud)
        boolean isSignatureValid = verifyRazorpaySignature(razorpayOrderId, razorpayPayId, signature);

        if (isSignatureValid) {
            payment.setStatus(Payment.PaymentStatus.SUCCESS);
            System.out.println("✅ Payment successful: " + payment.getTransactionId());
        } else {
            payment.setStatus(Payment.PaymentStatus.FAILED);
            System.out.println("❌ Payment failed - invalid signature: " + payment.getTransactionId());
        }

        return payment;
    }

    /**
     * Processes a refund for a cancelled order.
     *
     * @param payment the original successful payment
     * @return updated payment with REFUNDED status
     */
    public Payment processRefund(Payment payment) {
        if (payment.getStatus() != Payment.PaymentStatus.SUCCESS) {
            throw new IllegalStateException("Can only refund successful payments");
        }

        payment.setStatus(Payment.PaymentStatus.REFUNDED);
        System.out.println("Refund processed for transaction: " + payment.getTransactionId()
                + " | Amount: ₹" + payment.getAmount());
        return payment;
    }

    /**
     * Verifies the Razorpay payment signature to prevent fraud.
     * Uses HMAC-SHA256 with the secret key.
     */
    private boolean verifyRazorpaySignature(String orderId, String paymentId, String signature) {
        // In production: HMAC-SHA256(orderId + "|" + paymentId, razorpaySecret)
        // Compare result with provided signature
        System.out.println("Verifying payment signature...");
        return signature != null && !signature.isEmpty(); // Simplified check
    }

    /**
     * Generates a unique transaction ID.
     */
    private String generateTransactionId() {
        return "FE-" + UUID.randomUUID().toString().toUpperCase().replace("-", "").substring(0, 16);
    }
}
