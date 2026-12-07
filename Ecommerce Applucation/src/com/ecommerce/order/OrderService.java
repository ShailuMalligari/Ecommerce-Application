package com.ecommerce.order;

import java.util.LinkedList;
import java.util.Queue;
import com.ecommerce.payment.Payment;
import com.ecommerce.exception.PaymentFailedException;
import com.ecommerce.exception.OutOfStockException;
import com.ecommerce.inventory.InventoryService;
import com.ecommerce.cart.CartItem;
import com.ecommerce.repository.OrderRepository;

public class OrderService {
    private Queue<Order> pendingOrders = new LinkedList<>();
    private InventoryService inventoryService;
    private OrderRepository<Order> orderRepository;

    public OrderService(InventoryService inventoryService, OrderRepository<Order> orderRepository) {
        this.inventoryService = inventoryService;
        this.orderRepository = orderRepository;
    }

    public void placeOrder(Order order, Payment payment, java.util.List<CartItem> items)
            throws PaymentFailedException, OutOfStockException {
        if (order == null || payment == null || items == null || items.isEmpty())
            throw new IllegalArgumentException("Order, payment and cart items are required.");

        // Check all stock first, so a failed stock check does not partially reduce inventory.
        for (CartItem item : items) {
            if (item.getQuantity() <= 0 || item.getProduct().getStock() < item.getQuantity())
                throw new OutOfStockException("Insufficient stock for " + item.getProduct().getName());
        }

        if (!payment.pay(order.getTotalAmount()))
            throw new PaymentFailedException("Payment was not successful.");

        for (CartItem item : items)
            inventoryService.checkAndReduceStock(item.getProduct(), item.getQuantity());

        pendingOrders.offer(order);
        orderRepository.save(order);
    }

    public void processNextOrder() {
        Order order = pendingOrders.poll();
        if (order == null) {
            System.out.println("No pending orders.");
            return;
        }
        order.setStatus("PROCESSED");
        System.out.println("Processed order: " + order);
    }
}
