package services;

import java.util.HashMap;
import java.util.Map;
import models.Product;

/**
 * Handles inventory operations: stock validation, updates, low stock alerts.
 */
public class InventorySystem {

    private final Map<String, Product> products = new HashMap<>();
    private final int LOW_STOCK_THRESHOLD = 50; // Adjustable threshold

    public void addProduct(Product product) {
        products.put(product.getName(), product);
    }

    public boolean hasStock(String productName, int qty) {
        Product p = products.get(productName);
        return p != null && p.getStockLevel() >= qty;
    }

    public void reduceStock(String productName, int qty) {
        Product p = products.get(productName);
        if (p != null) {
            p.reduceStock(qty);
        }
    }

    public Product getProduct(String name) { return products.get(name); }

    /**
     * Checks for low stock and prints warnings.
     */
    public void checkLowStock() {
        for (Product p : products.values()) {
            if (p.getStockLevel() <= LOW_STOCK_THRESHOLD) {
                System.out.println(" Warning: Low stock for " + p.getName() + " | Remaining: " + p.getStockLevel());
            }
        }
    }
}
