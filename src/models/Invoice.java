package models;

import java.time.LocalDateTime;

public class Invoice {

    private Order order;
    private Payment payment;
    private LocalDateTime dateTime;

    public Invoice(Order order, Payment payment) {
        this.order = order;
        this.payment = payment;
        this.dateTime = LocalDateTime.now();
    }

    public void printInvoice() {
        System.out.println("\n------ INVOICE ------");
        System.out.println("Customer: " + order.getCustomer().getName());
        System.out.println("Total Amount: Rs " + order.getTotalAmount());
        System.out.println("Payment Method: " + payment.getPaymentMethod());
        System.out.println("Date: " + dateTime);
        System.out.println("---------------------");
    }
}
