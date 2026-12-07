package com.ecommerce.customer;

public class Customer {
    private static int count = 100;
    private final int customerId;
    private final String name;
    private final String email;

    public Customer(int customerId,String name, String email) {
        this.customerId = ++count;
        this.name = name;
        this.email = email;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}