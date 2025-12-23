package models;

/**
 * Represents a supplier providing oil products.
 *
 * TODO:
 * - Add delivery schedule and contract details.
 */
public class Supplier {

    private final String supplierId;
    private final String name;

    public Supplier(String supplierId, String name) {
        this.supplierId = supplierId;
        this.name = name;
    }

    public String getSupplierId() { return supplierId; }
    public String getName() { return name; }
}
