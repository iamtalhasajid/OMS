import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import models.*;
import services.*;

/**
 * Main console-based application.
 *
 * FEATURES:
 * - Multiple orders per session
 * - Updated inventory display
 * - Low stock alerts
 * - Payment handling
 * - Invoice generation
 * - Order history
 *
 * FUTURE ENHANCEMENTS:
 * - Admin login
 * - File handling
 * - Reports
 */
public class MainApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Initialize inventory
        InventorySystem inventory = new InventorySystem();
        inventory.addProduct(new Product("P01", "Diesel", 280.0, 3000));
        inventory.addProduct(new Product("P02", "Petrol", 264.0, 4000));
        inventory.addProduct(new Product("P03", "Kerosene", 180.0, 10000));

        // Initialize services
        OrderService orderService = new OrderService(inventory);
        OrderHistory orderHistory = new OrderHistory();

        // Supplier info
        Supplier supplier = new Supplier("S01", "Bukhari Oil Agency");

        // Customer input
        System.out.print("Enter Customer ID: ");
        String cid = input.nextLine();
        System.out.print("Enter Customer Name: ");
        String cname = input.nextLine();
        System.out.print("Enter Address: ");
        String caddress = input.nextLine();
        Customer customer = new Customer(cid, cname, caddress);

        boolean continueOrdering = true;

        while (continueOrdering) {

            System.out.println("\nAvailable Products:");
            for (Product p : new Product[]{
                    inventory.getProduct("Diesel"),
                    inventory.getProduct("Petrol"),
                    inventory.getProduct("Kerosene")}) {

                System.out.println(
                        p.getName() +
                        " | Price: Rs " + p.getPrice() +
                        " | Stock: " + p.getStockLevel()
                );
            }

            // Product selection
            System.out.print("\nEnter product name to order: ");
            String pname = input.nextLine();

            if (inventory.getProduct(pname) == null) {
                System.out.println("Invalid product name! Try again.");
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty = input.nextInt();
            input.nextLine(); // clear buffer

            Map<String, Integer> orderItems = new HashMap<>();
            orderItems.put(pname, qty);

            try {
                Order order = orderService.placeOrder(customer, orderItems);

                System.out.println("\nOrder Placed Successfully!");
                System.out.println("Customer: " + customer.getName());
                System.out.println("Product: " + pname);
                System.out.println("Supplier: " + supplier.getName());
                System.out.println("Quantity(Liters): " + qty);
                System.out.println("Total Amount: Rs " + order.getTotalAmount());

                // -------- PAYMENT SECTION --------
                System.out.println("\nSelect Payment Method:");
                System.out.println("1. Cash");
                System.out.println("2. Credit");
                System.out.println("3. Online Transfer");

                int choice = input.nextInt();
                input.nextLine();

                String paymentMethod;
                switch (choice) {
                    case 1 -> paymentMethod = "Cash";
                    case 2 -> paymentMethod = "Credit";
                    case 3 -> paymentMethod = "Online Transfer";
                    default -> paymentMethod = "Cash";
                }

                Payment payment = new Payment(paymentMethod, order.getTotalAmount());
                Invoice invoice = new Invoice(order, payment);
                orderHistory.addInvoice(invoice);

                invoice.printInvoice();

                // Low stock alert
                inventory.checkLowStock();

            } catch (IllegalArgumentException ex) {
                System.out.println("Order Failed: " + ex.getMessage());
            }

            // Continue?
            System.out.print("\nDo you want to place another order? (yes/no): ");
            String response = input.nextLine().trim().toLowerCase();
            continueOrdering = response.equals("yes");
        }

        // Final inventory display
        System.out.println("\nSession ended. Final Inventory Status:");
        System.out.println("--------------------------------------");
        for (Product p : new Product[]{
                inventory.getProduct("Diesel"),
                inventory.getProduct("Petrol"),
                inventory.getProduct("Kerosene")}) {

            System.out.println(p.getName() + " | Stock: " + p.getStockLevel());
        }

        // Order history report
        orderHistory.showAllInvoices();

        input.close();
    }
}
