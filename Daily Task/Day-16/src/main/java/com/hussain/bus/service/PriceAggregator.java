
package com.hussain.bus.service;

import com.hussain.bus.model.PriceQuote;
import com.hussain.bus.model.SupplierRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class PriceAggregator {

    private final SupplierClient client =
            new SupplierClient();

    // Convert a supplier exception into a failed result.
    private PriceQuote safeFetch(SupplierRequest request) {

        try {
            return client.fetchPrice(request);

        } catch (RuntimeException exception) {

            System.out.println(
                    "Error: " + exception.getMessage()
            );

            return PriceQuote.failed(
                    request.supplierName()
            );
        }
    }

    // APPROACH 1: Sequential execution
    public List<PriceQuote> fetchSequentially(
            List<SupplierRequest> requests) {

        List<PriceQuote> results = new ArrayList<>();

        for (SupplierRequest request : requests) {
            results.add(safeFetch(request));
        }

        return results;
    }

    // APPROACH 2: ExecutorService + Callable + Future
    public List<PriceQuote> fetchUsingFuture(
            List<SupplierRequest> requests) {

        ExecutorService executor =
                Executors.newFixedThreadPool(requests.size());

        List<Future<PriceQuote>> futures =
                new ArrayList<>();

        List<PriceQuote> results =
                new ArrayList<>();

        try {

            // Submit tasks concurrently.
            for (SupplierRequest request : requests) {

                Future<PriceQuote> future =
                        executor.submit(
                                () -> safeFetch(request)
                        );

                futures.add(future);
            }

            // Retrieve results.
            for (Future<PriceQuote> future : futures) {

                try {
                    results.add(future.get());

                } catch (ExecutionException exception) {

                    results.add(
                            PriceQuote.failed("Unknown supplier")
                    );

                } catch (InterruptedException exception) {

                    Thread.currentThread().interrupt();

                    results.add(
                            PriceQuote.failed("Interrupted")
                    );

                    break;
                }
            }

        } finally {
            executor.shutdown();
        }

        return results;
    }

    // Helper method for CompletableFuture.
    private CompletableFuture<PriceQuote> fetchAsync(
            SupplierRequest request,
            ExecutorService executor) {

        return CompletableFuture
                .supplyAsync(
                        () -> client.fetchPrice(request),
                        executor
                )
                .exceptionally(exception -> {

                    System.out.println(
                            "Async error: "
                                    + exception.getMessage()
                    );

                    return PriceQuote.failed(
                            request.supplierName()
                    );
                });
    }

    // APPROACH 3: CompletableFuture
    public List<PriceQuote> fetchUsingCompletableFuture(
            List<SupplierRequest> requests) {

        ExecutorService executor =
                Executors.newFixedThreadPool(requests.size());

        try {

            List<CompletableFuture<PriceQuote>> futures =
                    requests.stream()
                            .map(request ->
                                    fetchAsync(request, executor)
                            )
                            .toList();

            // Demonstrate thenCombine with the first two suppliers.
            CompletableFuture<String> comparison =
                    futures.get(0).thenCombine(
                            futures.get(1),
                            (first, second) -> {

                                if (!first.status().equals("SUCCESS")) {
                                    return "First supplier unavailable";
                                }

                                if (!second.status().equals("SUCCESS")) {
                                    return "Second supplier unavailable";
                                }

                                return first.price() <= second.price()
                                        ? first.supplierName()
                                            + " has the lower price"
                                        : second.supplierName()
                                            + " has the lower price";
                            }
                    );

            // Wait until every supplier future completes.
            CompletableFuture<Void> allCompleted =
                    CompletableFuture.allOf(
                            futures.toArray(
                                    new CompletableFuture[0]
                            )
                    );

            // Collect all completed results.
            List<PriceQuote> results =
                    allCompleted.thenApply(ignored ->
                            futures.stream()
                                    .map(CompletableFuture::join)
                                    .toList()
                    ).join();

            System.out.println(
                    "Price comparison: " + comparison.join()
            );

            return results;

        } finally {
            executor.shutdown();
        }
    }
}
