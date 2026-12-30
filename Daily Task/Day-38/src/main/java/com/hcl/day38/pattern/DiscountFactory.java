package com.hcl.day38.pattern;

import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class DiscountFactory {

    private final Map<String, DiscountStrategy> strategies;

    public DiscountFactory(Map<String, DiscountStrategy> strategies) {
        this.strategies = strategies;
    }

    public DiscountStrategy getStrategy(String type) {
        String beanName;

        switch (type.toUpperCase()) {
            case "REGULAR" -> beanName = "regularDiscountStrategy";
            case "PREMIUM" -> beanName = "premiumDiscountStrategy";
            default -> throw new IllegalArgumentException(
                    "Unsupported discount type: " + type);
        }

        return strategies.get(beanName);
    }
}