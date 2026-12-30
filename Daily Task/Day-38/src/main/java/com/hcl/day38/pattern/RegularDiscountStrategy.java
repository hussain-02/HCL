package com.hcl.day38.pattern;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class RegularDiscountStrategy implements DiscountStrategy {

    @Override
    public BigDecimal calculateDiscount(BigDecimal amount) {
        return amount.multiply(new BigDecimal("0.05"));
    }
}