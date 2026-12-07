package com.ecommerce.inventory;

import com.ecommerce.product.Product;
import com.ecommerce.exception.OutOfStockException;

public class InventoryService {
    public void checkAndReduceStock(Product product, int quantity) throws OutOfStockException {
        if (product == null || quantity <= 0 || product.getStock() < quantity)
            throw new OutOfStockException("Requested quantity is not available.");
        product.reduceStock(quantity);
    }
}
