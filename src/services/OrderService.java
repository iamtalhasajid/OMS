package services;

import java.util.Map;
import models.*;
import utils.AuditLog;

/**
 * Handles complete order placement workflow:
 * - Validates stock
 * - Creates order items
 * - Updates inventory
 * - Logs the event

 */
public class OrderService {
    private final InventorySystem inventory;

    public OrderService(InventorySystem inventory) {
        this.inventory = inventory;
    }

    public Order placeOrder(Customer customer, Map<String, Integer> orderItems) {

        Order order = new Order("ORD-" + System.currentTimeMillis(), customer);

        // Validate all stock before updating inventory
        for (String productName : orderItems.keySet()) {
            int qty = orderItems.get(productName);
            if (!inventory.hasStock(productName, qty)) {
                throw new IllegalArgumentException("Stock unavailable for: " + productName);
            }
        }

        // Stock is valid -> reduce stock and add items
        for (String productName : orderItems.keySet()) {
            Product p = inventory.getProduct(productName);
            int qty = orderItems.get(productName);
            inventory.reduceStock(productName, qty);
            order.addItem(new OrderItem(p, qty));
        }

        AuditLog.write("Order Placed | Customer: " + customer.getName() + " | Total: " + order.getTotalAmount());
        return order;
    }
}
