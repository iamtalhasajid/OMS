package services;

import java.util.ArrayList;
import java.util.List;
import models.Invoice;

public class OrderHistory {

    private List<Invoice> invoices = new ArrayList<>();

    public void addInvoice(Invoice invoice) {
        invoices.add(invoice);
    }

    public void showAllInvoices() {
        System.out.println("\n===== ORDER HISTORY =====");
        for (Invoice inv : invoices) {
            inv.printInvoice();
        }
    }
}
