package org.aurora.service;

import org.springframework.stereotype.Component;

/**
 * Simulates payment processing. In real life you'd integrate with a payment gateway.
 */
@Component
class PaymentProcessor {
    /**
     * Simulated credit card payment.
     * @return true when payment successful, false otherwise
     */
    public boolean processCreditCard(String cardNumber, String cardHolder, String expiry, String cvv, double amount) {
        // demo logic: accept if card number length >= 12
        if (cardNumber == null || cardNumber.length() < 12) return false;
        // pretend we validated and charged the card
        return true;
    }
}

