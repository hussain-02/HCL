
package com.hussain.bus.model;

public record PriceQuote(
        String supplierName,
        double price,
        String status
) {

    public static PriceQuote success(
            String supplierName,
            double price) {

        return new PriceQuote(
                supplierName,
                price,
                "SUCCESS"
        );
    }

    public static PriceQuote failed(
            String supplierName) {

        return new PriceQuote(
                supplierName,
                0.0,
                "FAILED"
        );
    }
}
