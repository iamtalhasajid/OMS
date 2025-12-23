package models;

/**
 * Represents an oil product stored in the agency inventory.
 *
 * WARNING:
 * - Stock operations must be validated before calling reduceStock().
 * - Calling reduceStock() without validation may cause negative inventory.
 *
 * TODO:
 * - Implement dynamic pricing if required.
 */
public class Product {

    private final String productId;
    private final String name;
    private double price;
    private int stockLevel;

    public Product(String productId, String name, double price, int stockLevel) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockLevel = stockLevel;
    }

    public void reduceStock(int quantity) {
        if (quantity > stockLevel) {
            throw new IllegalArgumentException("Not enough stock for product: " + name);
        }
        this.stockLevel -= quantity;
    }

    public int getStockLevel() { return stockLevel; }
    public double getPrice() { return price; }
    public String getName() { return name; }
}
