package com.ecommerce.repository;

import com.ecommerce.order.Order;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository<T extends Order> {
    private final List<T> orders = new ArrayList<>();

    public void save(T order) { orders.add(order); }
    public List<T> findAll() { return new ArrayList<>(orders); }
}
