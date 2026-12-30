package com.hcl.studentapi.assignment10.strategy;

import org.springframework.stereotype.Component;

@Component
public class RegularDiscountStrategy implements DiscountStrategy {

    @Override
    public double calculateDiscount(double price) {
        return price * 0.05;
    }
}
