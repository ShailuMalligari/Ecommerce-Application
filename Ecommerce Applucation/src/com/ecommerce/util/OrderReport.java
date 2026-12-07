package com.ecommerce.util;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import com.ecommerce.order.Order;

public class OrderReport {
    public void generateReport(List<? extends Order> orders) {
        try (FileWriter writer = new FileWriter("orders.txt")) {
            for (Order order : orders) writer.write(order + System.lineSeparator());
            System.out.println("Order report written to orders.txt");
        } catch (IOException e) {
            System.out.println("Could not write order report: " + e.getMessage());
        }
    }
}
