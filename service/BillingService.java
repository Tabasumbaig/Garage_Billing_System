package service;

import entity.Invoice; // ✅ Import the Invoice class
import java.sql.SQLException;
import java.util.List;

public class BillingService {
    public CustomerService customerService = new CustomerService();
    public InvoiceService invoiceService = new InvoiceService();

    public void createInvoice(int customerId, int vehicleId, List<Integer> serviceIds) throws SQLException {
        for (int serviceId : serviceIds) {
            invoiceService.addInvoices(new Invoice(0, customerId, vehicleId, serviceId)); // ✅ fixed method name to addInvoices
        }
        System.out.println("Invoice generated successfully");
    }

    public void showAllInvoices() throws SQLException {
        List<Invoice> invoices = invoiceService.getAllInvoices();
        for (Invoice invoice : invoices) {
            System.out.println(invoice);
        }
    }
}
