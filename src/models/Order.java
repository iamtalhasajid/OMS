package models;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a complete customer order in the Bukhari Oil Agency system.
 *
 * WARNINGS:
 * - Finalize orders only after inventory validation to avoid negative stock.
 */
public class Order {

    private final String orderId;     
    private final Customer customer;
    private final List<OrderItem> items = new ArrayList<>(); 
    private double totalAmount;      

    /**
     * Constructs a new Order for a customer.
     * 
     * CONSEQUENCES:
     * - Creating an order without validating inventory may lead to stock inconsistency.
     */
    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
    }

    /**
     * Adds a product item to the order.
     * 
     * WARNING: Ensure inventory has sufficient stock before adding the item.
     */
    public void addItem(OrderItem item) {
        items.add(item);
        totalAmount += item.getTotalPrice();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    /**
     * Returns the customer associated with this order.
     */
    public Customer getCustomer() {
        return customer;
    }

    public String getOrderId() {
        return orderId;
    }
}
