package com.ecommerce.repository;

import com.ecommerce.product.Product;
import java.util.HashMap;
import java.util.Map;

public class ProductRepository<T extends Product> {
    private final Map<Integer, T> products = new HashMap<>();

    public void addProduct(T product) {
        if (product == null) throw new IllegalArgumentException("Product cannot be null.");
        products.put(product.getProductId(), product);
    }

    public T findProduct(int productId) { return products.get(productId); }
    public void displayProducts() { products.values().stream().sorted().forEach(System.out::println); }
    public void deleteProduct(int productId) { products.remove(productId); }
    public java.util.List<T> findAll() { return new java.util.ArrayList<>(products.values()); }
}
