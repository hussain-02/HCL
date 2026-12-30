package com.hcl.day38.dto;

import java.math.BigDecimal;

public class OrderResponse {

    private final Long orderId;
    private final String customerName;
    private final BigDecimal originalAmount;
    private final BigDecimal discount;
    private final BigDecimal finalAmount;
    private final String paymentStatus;

    private OrderResponse(Builder builder) {
        this.orderId = builder.orderId;
        this.customerName = builder.customerName;
        this.originalAmount = builder.originalAmount;
        this.discount = builder.discount;
        this.finalAmount = builder.finalAmount;
        this.paymentStatus = builder.paymentStatus;
    }

    public Long getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public BigDecimal getOriginalAmount() { return originalAmount; }
    public BigDecimal getDiscount() { return discount; }
    public BigDecimal getFinalAmount() { return finalAmount; }
    public String getPaymentStatus() { return paymentStatus; }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long orderId;
        private String customerName;
        private BigDecimal originalAmount;
        private BigDecimal discount;
        private BigDecimal finalAmount;
        private String paymentStatus;

        public Builder orderId(Long value) {
            this.orderId = value;
            return this;
        }

        public Builder customerName(String value) {
            this.customerName = value;
            return this;
        }

        public Builder originalAmount(BigDecimal value) {
            this.originalAmount = value;
            return this;
        }

        public Builder discount(BigDecimal value) {
            this.discount = value;
            return this;
        }

        public Builder finalAmount(BigDecimal value) {
            this.finalAmount = value;
            return this;
        }

        public Builder paymentStatus(String value) {
            this.paymentStatus = value;
            return this;
        }

        public OrderResponse build() {
            return new OrderResponse(this);
        }
    }
}