package com.ecommerce.cart;

import com.ecommerce.product.Product;

public class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        if (product == null || quantity <= 0) throw new IllegalArgumentException("Invalid cart item.");
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getSubtotal() { return product.getPrice() * quantity; }

    @Override
    public String toString() {
        return product.getName() + " x " + quantity + " = " + String.format("%.2f", getSubtotal());
    }
}
