
package com.hussain.bus.model;

import java.time.LocalDate;

public class Subscription {

    private final int subscriptionId;
    private final String customerName;
    private final LocalDate startDate;
    private final int durationMonths;
    private final int gracePeriodDays;

    public Subscription(
            int subscriptionId,
            String customerName,
            LocalDate startDate,
            int durationMonths,
            int gracePeriodDays) {

        if (durationMonths <= 0) {
            throw new IllegalArgumentException(
                    "Duration must be greater than zero"
            );
        }

        if (gracePeriodDays < 0) {
            throw new IllegalArgumentException(
                    "Grace period cannot be negative"
            );
        }

        this.subscriptionId = subscriptionId;
        this.customerName = customerName;
        this.startDate = startDate;
        this.durationMonths = durationMonths;
        this.gracePeriodDays = gracePeriodDays;
    }

    public int getSubscriptionId() {
        return subscriptionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public int getGracePeriodDays() {
        return gracePeriodDays;
    }
}
