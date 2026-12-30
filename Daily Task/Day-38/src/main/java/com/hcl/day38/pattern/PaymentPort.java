package com.hcl.day38.pattern;

import java.math.BigDecimal;

public interface PaymentPort {
    String processPayment(BigDecimal amount);
}