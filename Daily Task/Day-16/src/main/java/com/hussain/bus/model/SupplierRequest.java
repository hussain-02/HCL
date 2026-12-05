
package com.hussain.bus.model;

public record SupplierRequest(
        String supplierName,
        double price,
        long delayMillis,
        boolean shouldFail
) {
}
