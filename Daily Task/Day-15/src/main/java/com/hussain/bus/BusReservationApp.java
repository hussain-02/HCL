
package com.hussain.bus;

import com.hussain.bus.model.Subscription;
import com.hussain.bus.service.SubscriptionCalculator;
import com.hussain.bus.service.SubscriptionRepository;

import java.time.LocalDate;
import java.util.Optional;

public class BusReservationApp {

    public static void main(String[] args) {

        SubscriptionRepository repository =
                new SubscriptionRepository();

        SubscriptionCalculator calculator =
                new SubscriptionCalculator();

        Subscription subscription = new Subscription(
                101,
                "Hussain",
                LocalDate.of(2026, 10, 1),
                3,
                7
        );

        repository.save(subscription);

        int searchId = 101;

        Optional<Subscription> result =
                repository.findById(searchId);

        result.ifPresentOrElse(
                found -> {

                    LocalDate today = LocalDate.now();

                    LocalDate expiry =
                            calculator.calculateExpiryDate(found);

                    LocalDate graceEnd =
                            calculator.calculateGracePeriodEnd(found);

                    System.out.println("Customer: "
                            + found.getCustomerName());

                    System.out.println("Start date: "
                            + calculator.formatDate(found.getStartDate()));

                    System.out.println("Expiry date: "
                            + calculator.formatDate(expiry));

                    System.out.println("Grace period ends: "
                            + calculator.formatDate(graceEnd));

                    System.out.println("Days remaining: "
                            + calculator.calculateDaysRemaining(
                                    found, today));

                    System.out.println("Active: "
                            + calculator.isActive(found, today));

                    System.out.println("Within grace period: "
                            + calculator.isWithinGracePeriod(found, today));
                },
                () -> System.out.println(
                        "Subscription not found: " + searchId
                )
        );
    }
}
