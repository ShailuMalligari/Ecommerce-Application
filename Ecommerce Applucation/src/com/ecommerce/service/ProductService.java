package com.ecommerce.service;

import com.ecommerce.product.Product;
import com.ecommerce.repository.ProductRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProductService {
    private final ProductRepository<Product> repository;

    public ProductService(ProductRepository<Product> repository) { this.repository = repository; }

    public Product search(int productId) { return repository.findProduct(productId); }

    public List<Product> search(String name) {
        List<Product> matches = new ArrayList<>();
        for (Product product : repository.findAll())
            if (product.getName().toLowerCase().contains(name.toLowerCase())) matches.add(product);
        return matches;
    }

    public List<Product> search(double minimumPrice, double maximumPrice) {
        List<Product> matches = new ArrayList<>();
        for (Product product : repository.findAll())
            if (product.getPrice() >= minimumPrice && product.getPrice() <= maximumPrice) matches.add(product);
        return matches;
    }

    public void displayProducts(List<? extends Product> products) {
        products.stream().sorted(Comparator.comparingDouble(Product::getPrice)).forEach(System.out::println);
    }

    public void sortByPrice(List<Product> products) {
        products.sort(Comparator.comparingDouble(Product::getPrice));
    }
}
