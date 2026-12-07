package com.ecommerce.cart;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart<T extends CartItem> {
    private final List<T> items = new ArrayList<>();

    public void addItem(T item) { items.add(item); }
    public void removeItem(T item) { items.remove(item); }

    public double calculateTotal() {
        return items.stream().mapToDouble(CartItem::getSubtotal).sum();
    }

    public void displayCart() { items.forEach(System.out::println); }
    public List<T> getItems() { return new ArrayList<>(items); }
}