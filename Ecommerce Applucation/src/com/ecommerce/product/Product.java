package com.ecommerce.product;

public abstract class Product implements Comparable<Product> {
    private int productId;
    private String name;
    private double price;
    private int stock;

    public Product(int productId, String name, double price, int stock) {
        if (productId <= 0 || name == null || name.isBlank() || price < 0 || stock < 0)
            throw new IllegalArgumentException("Invalid product details.");
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public abstract double calculateDiscount();

    public void reduceStock(int quantity) {
        if (quantity <= 0 || quantity > stock) throw new IllegalArgumentException("Invalid stock reduction.");
        stock -= quantity;
    }

    @Override
    public int compareTo(Product other) { return Integer.compare(productId, other.productId); }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id=" + productId + ", name='" + name
                + "', price=" + String.format("%.2f", price) + ", stock=" + stock + "}";
    }
}
