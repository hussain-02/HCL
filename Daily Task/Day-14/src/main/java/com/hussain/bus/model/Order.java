package com.hussain.bus.model;

public class Order {

    private final int orderId;
    private final String customer;
    private final String category;
    private final String product;
    private final String status;
    private final int quantity;
    private final double unitPrice;

    public Order(
            int orderId,
            String customer,
            String category,
            String product,
            String status,
            int quantity,
            double unitPrice) {

        this.orderId = orderId;
        this.customer = customer;
        this.category = category;
        this.product = product;
        this.status = status;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public String getCategory() {
        return category;
    }

    public String getProduct() {
        return product;
    }

    public String getStatus() {
        return status;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getTotal() {
        return quantity * unitPrice;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", customer='" + customer + '\'' +
                ", category='" + category + '\'' +
                ", product='" + product + '\'' +
                ", status='" + status + '\'' +
                ", quantity=" + quantity +
                ", total=" + getTotal() +
                '}';
    }
}