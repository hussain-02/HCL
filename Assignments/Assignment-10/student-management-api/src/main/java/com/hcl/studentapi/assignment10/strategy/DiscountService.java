package com.hcl.studentapi.assignment10.strategy;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class DiscountService {

    private final DiscountStrategy discountStrategy;

    public DiscountService(
            @Qualifier("regularDiscountStrategy")
            DiscountStrategy discountStrategy
    ) {
        this.discountStrategy = discountStrategy;
    }

    public double getDiscount(double price) {

        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        return discountStrategy.calculateDiscount(price);
    }
}
