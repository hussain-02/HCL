package com.hcl.day38.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "purchase_orders")
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private BigDecimal originalAmount;
    private String discountType;
    private BigDecimal finalAmount;

    public PurchaseOrder() {}

    public PurchaseOrder(
            String customerName,
            BigDecimal originalAmount,
            String discountType,
            BigDecimal finalAmount) {
        this.customerName = customerName;
        this.originalAmount = originalAmount;
        this.discountType = discountType;
        this.finalAmount = finalAmount;
    }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public BigDecimal getOriginalAmount() { return originalAmount; }
    public String getDiscountType() { return discountType; }
    public BigDecimal getFinalAmount() { return finalAmount; }
}