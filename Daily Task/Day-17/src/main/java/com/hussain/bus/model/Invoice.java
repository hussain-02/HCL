
package com.hussain.bus.model;

import java.util.Objects;

public record Invoice(
        int invoiceId,
        String customerName,
        String category,
        double amount,
        PaymentStatus status
) {

    public Invoice {

        if (invoiceId <= 0) {
            throw new IllegalArgumentException(
                    "Invoice ID must be positive"
            );
        }

        customerName = Objects.requireNonNull(
                customerName,
                "Customer name cannot be null"
        ).strip();

        category = Objects.requireNonNull(
                category,
                "Category cannot be null"
        ).strip();

        Objects.requireNonNull(
                status,
                "Payment status cannot be null"
        );

        if (customerName.isBlank()) {
            throw new IllegalArgumentException(
                    "Customer name cannot be blank"
            );
        }

        if (category.isBlank()) {
            throw new IllegalArgumentException(
                    "Category cannot be blank"
            );
        }

        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Amount cannot be negative"
            );
        }
    }
}
