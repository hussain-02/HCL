
package com.hussain.bus.service;

import com.hussain.bus.model.Subscription;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class SubscriptionCalculator {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public LocalDate calculateExpiryDate(
            Subscription subscription) {

        return subscription.getStartDate()
                .plusMonths(subscription.getDurationMonths());
    }

    public long calculateDaysRemaining(
            Subscription subscription,
            LocalDate currentDate) {

        LocalDate expiryDate =
                calculateExpiryDate(subscription);

        return Period.between(
                currentDate,
                expiryDate
        ).getDays()
                + Period.between(currentDate, expiryDate)
                .getMonths() * 30L
                + Period.between(currentDate, expiryDate)
                .getYears() * 365L;
    }

    public LocalDate calculateGracePeriodEnd(
            Subscription subscription) {

        return calculateExpiryDate(subscription)
                .plusDays(subscription.getGracePeriodDays());
    }

    public boolean isActive(
            Subscription subscription,
            LocalDate currentDate) {

        LocalDate expiryDate =
                calculateExpiryDate(subscription);

        return !currentDate.isAfter(expiryDate);
    }

    public boolean isWithinGracePeriod(
            Subscription subscription,
            LocalDate currentDate) {

        LocalDate expiryDate =
                calculateExpiryDate(subscription);

        LocalDate graceEnd =
                calculateGracePeriodEnd(subscription);

        return currentDate.isAfter(expiryDate)
                && !currentDate.isAfter(graceEnd);
    }

    public String formatDate(LocalDate date) {
        return date.format(FORMATTER);
    }
}
