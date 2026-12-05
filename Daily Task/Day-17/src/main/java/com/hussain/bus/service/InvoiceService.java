
package com.hussain.bus.service;

import com.hussain.bus.model.Invoice;
import com.hussain.bus.model.Paid;
import com.hussain.bus.model.Pending;
import com.hussain.bus.model.Overdue;
import com.hussain.bus.model.PaymentStatus;

public class InvoiceService {

    public String getPaymentStatus(PaymentStatus status) {

        return switch (status) {

            case Paid paid ->
                    "PAYMENT COMPLETED";

            case Pending pending ->
                    "PAYMENT PENDING";

            case Overdue overdue ->
                    "PAYMENT OVERDUE";
        };
    }

    public double calculateTaxRate(String category) {

        return switch (category.strip().toUpperCase()) {

            case "BUS" -> 0.05;

            case "HOTEL" -> 0.12;

            case "OTHER" -> 0.18;

            default -> 0.0;
        };
    }

    public double calculateTotal(Invoice invoice) {

        double taxRate =
                calculateTaxRate(invoice.category());

        return invoice.amount()
                + invoice.amount() * taxRate;
    }

    public String generateInvoiceReport(Invoice invoice) {

        var status =
                getPaymentStatus(invoice.status());

        var taxRate =
                calculateTaxRate(invoice.category());

        var total =
                calculateTotal(invoice);

        String report = """
                ==================================
                       BUS INVOICE REPORT
                ==================================
                Invoice ID : %d
                Customer   : %s
                Category   : %s
                Amount     : Rs. %.2f
                Tax Rate   : %.0f%%
                Total      : Rs. %.2f
                Status     : %s
                ==================================
                """.formatted(
                invoice.invoiceId(),
                invoice.customerName(),
                invoice.category(),
                invoice.amount(),
                taxRate * 100,
                total,
                status
        );

        return report;
    }
}
