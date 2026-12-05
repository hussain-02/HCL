
package com.hussain.bus;

import com.hussain.bus.model.PriceQuote;
import com.hussain.bus.model.SupplierRequest;
import com.hussain.bus.service.PriceAggregator;

import java.util.List;

public class BusReservationApp {

    public static void main(String[] args) {

        PriceAggregator aggregator =
                new PriceAggregator();

        List<SupplierRequest> requests = List.of(

                new SupplierRequest(
                        "Supplier A",
                        850.0,
                        1500,
                        false
                ),

                new SupplierRequest(
                        "Supplier B",
                        900.0,
                        1800,
                        false
                ),

                new SupplierRequest(
                        "Supplier C",
                        750.0,
                        1200,
                        true
                )
        );

        System.out.println(
                "\n========== SEQUENTIAL EXECUTION =========="
        );

        long start = System.currentTimeMillis();

        List<PriceQuote> sequentialResults =
                aggregator.fetchSequentially(requests);

        long sequentialTime =
                System.currentTimeMillis() - start;

        printResults(sequentialResults);

        System.out.println(
                "Sequential time: " + sequentialTime + " ms"
        );

        System.out.println(
                "\n========== EXECUTOR SERVICE + FUTURE =========="
        );

        start = System.currentTimeMillis();

        List<PriceQuote> futureResults =
                aggregator.fetchUsingFuture(requests);

        long futureTime =
                System.currentTimeMillis() - start;

        printResults(futureResults);

        System.out.println(
                "Future execution time: " + futureTime + " ms"
        );

        System.out.println(
                "\n========== COMPLETABLE FUTURE =========="
        );

        start = System.currentTimeMillis();

        List<PriceQuote> asyncResults =
                aggregator.fetchUsingCompletableFuture(requests);

        long asyncTime =
                System.currentTimeMillis() - start;

        printResults(asyncResults);

        System.out.println(
                "CompletableFuture time: " + asyncTime + " ms"
        );
    }

    private static void printResults(
            List<PriceQuote> results) {

        for (PriceQuote quote : results) {

            if (quote.status().equals("SUCCESS")) {

                System.out.println(
                        quote.supplierName()
                                + " | Price: ₹"
                                + quote.price()
                                + " | "
                                + quote.status()
                );

            } else {

                System.out.println(
                        quote.supplierName()
                                + " | "
                                + quote.status()
                );
            }
        }
    }
}
