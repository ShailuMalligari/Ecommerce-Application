package com.ecommerce.service;

import com.ecommerce.cart.ShoppingCart;
import com.ecommerce.cart.CartItem;
import com.ecommerce.exception.InvalidCouponException;

public class CartService {
    public void addItem(ShoppingCart<CartItem> cart, CartItem item) { cart.addItem(item); }
    public void removeItem(ShoppingCart<CartItem> cart, CartItem item) { cart.removeItem(item); }
    public double calculateTotal(ShoppingCart<CartItem> cart) { return cart.calculateTotal(); }

    public double applyCoupon(double total, String couponCode) throws InvalidCouponException {
        if ("SAVE10".equalsIgnoreCase(couponCode)) return total * 0.90;
        if ("SAVE5".equalsIgnoreCase(couponCode)) return total * 0.95;
        throw new InvalidCouponException("Invalid or expired coupon code.");
    }
}
