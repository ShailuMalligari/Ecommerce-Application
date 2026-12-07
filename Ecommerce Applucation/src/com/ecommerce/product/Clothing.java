package com.ecommerce.product;

public class Clothing extends Product {
    private final String size;

    public Clothing(int id, String name, double price, int stock, String size) {
        super(id, name, price, stock);
        this.size = size;
    }

    public String getSize() { return size; }
    @Override
    public double calculateDiscount() { return getPrice() * 0.15; }
}
