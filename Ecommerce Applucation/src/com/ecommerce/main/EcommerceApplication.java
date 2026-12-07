package com.ecommerce.main;

import com.ecommerce.cart.*;
import com.ecommerce.customer.Customer;
import com.ecommerce.exception.*;
import com.ecommerce.inventory.InventoryService;
import com.ecommerce.order.*;
import com.ecommerce.payment.*;
import com.ecommerce.product.*;
import com.ecommerce.repository.*;
import com.ecommerce.service.*;
import com.ecommerce.util.OrderReport;

public class EcommerceApplication {
    public static void main(String[] args) {
        Customer customer = new Customer(1, "Ravi", "ravi@example.com");
        ProductRepository<Product> productRepository = new ProductRepository<>();
        productRepository.addProduct(new Electronics(101, "Headphones", 2500, 10, 12));
        productRepository.addProduct(new Clothing(102, "T-Shirt", 800, 20, "M"));
        productRepository.addProduct(new Book(103, "Java Programming", 600, 15, "James"));

        ProductService productService = new ProductService(productRepository);
        System.out.println("Products:");
        productRepository.displayProducts();
        System.out.println("\nSearch by name:");
        productService.displayProducts(productService.search("Java"));
        System.out.println("\nSearch by price:");
        productService.displayProducts(productService.search(500, 1000));

        ShoppingCart<CartItem> cart = new ShoppingCart<>();
        CartService cartService = new CartService();
        cartService.addItem(cart, new CartItem(productRepository.findProduct(101), 1));
        cartService.addItem(cart, new CartItem(productRepository.findProduct(103), 2));

        System.out.println("\nCart:");
        cart.displayCart();
        double total = cartService.calculateTotal(cart);

        try {
            total = cartService.applyCoupon(total, "SAVE10");
            System.out.println("Total after coupon: " + String.format("%.2f", total));

            Order order = new Order(5001, customer, total);
            OrderRepository<Order> orderRepository = new OrderRepository<>();
            InventoryService inventoryService = new InventoryService();
            OrderService orderService = new OrderService(inventoryService, orderRepository);

            Payment payment = new UPI(); 
            orderService.placeOrder(order, payment, cart.getItems());
            orderService.processNextOrder();

            System.out.println("\nOrder history:");
            orderRepository.findAll().forEach(System.out::println);
            new OrderReport().generateReport(orderRepository.findAll());
        } catch (InvalidCouponException | PaymentFailedException | OutOfStockException e) {
            System.out.println("Checkout failed: " + e.getMessage());
        } finally {
            System.out.println("E-commerce demonstration finished.");
        }
    }
}
