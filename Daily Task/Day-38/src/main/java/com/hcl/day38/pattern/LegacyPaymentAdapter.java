package com.hcl.day38.pattern;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class LegacyPaymentAdapter implements PaymentPort {

    private final LegacyPaymentProvider provider =
            new LegacyPaymentProvider();

    @Override
    public String processPayment(BigDecimal amount) {
        return provider.makePayment(amount.doubleValue());
    }
}