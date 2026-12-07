package com.ecommerce.order;

import java.time.LocalDateTime;
import com.ecommerce.customer.Customer;

public class Order {
    private int orderId;
    private Customer customer;
    private double totalAmount;
    private String status;
    private LocalDateTime orderDate;

    public Order(int orderId, Customer customer, double totalAmount) {
        if (customer == null || totalAmount <= 0) throw new IllegalArgumentException("Invalid order.");
        this.orderId = orderId;
        this.customer = customer;
        this.totalAmount = totalAmount;
        this.status = "PLACED";
        this.orderDate = LocalDateTime.now();
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Order{id=" + orderId + ", customer=" + customer.getName()
                + ", total=" + String.format("%.2f", totalAmount)
                + ", status='" + status + "', date=" + orderDate + "}";
    }
}
