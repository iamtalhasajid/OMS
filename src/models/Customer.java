package models;

/**
 * Represents a customer purchasing oil from the agency.
 *
 * TODO:
 * - Add email or contact number in real deployment.
 */
public class Customer {

    private final String customerId;
    private final String name;
    private final String address;

    public Customer(String customerId, String name, String address) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getAddress() { return address; }
}
