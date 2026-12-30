package com.hcl.day38.dto;

import java.math.BigDecimal;

public record OrderRequest(
        String customerName,
        BigDecimal amount,
        String discountType) {
}