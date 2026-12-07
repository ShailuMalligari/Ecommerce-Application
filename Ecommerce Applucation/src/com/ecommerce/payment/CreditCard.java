package com.ecommerce.payment;

import com.ecommerce.exception.PaymentFailedException;

public class CreditCard implements Payment {
    @Override
    public boolean pay(double amount) throws PaymentFailedException {
        if (amount <= 0) throw new PaymentFailedException("Payment amount must be positive.");
        System.out.println("Simulated credit-card payment successful: " + amount);
        return true;
    }
}
