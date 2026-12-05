
package com.hussain.bus.service;

import com.hussain.bus.model.PriceQuote;
import com.hussain.bus.model.SupplierRequest;

public class SupplierClient {

    public PriceQuote fetchPrice(SupplierRequest request) {

        try {
            System.out.println(
                    Thread.currentThread().getName()
                            + " fetching from "
                            + request.supplierName()
            );

            Thread.sleep(request.delayMillis());

            if (request.shouldFail()) {
                throw new IllegalStateException(
                        request.supplierName()
                                + " is currently unavailable"
                );
            }

            return PriceQuote.success(
                    request.supplierName(),
                    request.price()
            );

        } catch (InterruptedException exception) {

            Thread.currentThread().interrupt();

            throw new IllegalStateException(
                    "Price fetching was interrupted",
                    exception
            );
        }
    }
}
