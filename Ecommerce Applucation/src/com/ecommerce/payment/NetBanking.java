package com.ecommerce.payment;

import com.ecommerce.exception.PaymentFailedException;

public class NetBanking implements Payment {
    @Override
    public boolean pay(double amount) throws PaymentFailedException {
        if (amount <= 0) throw new PaymentFailedException("Payment amount must be positive.");
        System.out.println("Simulated net-banking payment successful: " + amount);
        return true;
    }
}
