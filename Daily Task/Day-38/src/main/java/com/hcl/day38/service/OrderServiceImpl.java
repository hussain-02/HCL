package com.hcl.day38.service;

import com.hcl.day38.dto.OrderRequest;
import com.hcl.day38.dto.OrderResponse;
import com.hcl.day38.entity.PurchaseOrder;
import com.hcl.day38.pattern.*;
import com.hcl.day38.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repository;
    private final DiscountFactory discountFactory;
    private final PaymentPort paymentPort;

    public OrderServiceImpl(
            OrderRepository repository,
            DiscountFactory discountFactory,
            PaymentPort paymentPort) {
        this.repository = repository;
        this.discountFactory = discountFactory;
        this.paymentPort = paymentPort;
    }

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request) {

        if (request.customerName() == null ||
                request.customerName().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }

        if (request.amount() == null ||
                request.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        DiscountStrategy strategy =
                discountFactory.getStrategy(request.discountType());

        BigDecimal discount =
                strategy.calculateDiscount(request.amount());

        BigDecimal finalAmount =
                request.amount().subtract(discount);

        PurchaseOrder order = new PurchaseOrder(
                request.customerName(),
                request.amount(),
                request.discountType(),
                finalAmount);

        PurchaseOrder saved = repository.save(order);

        String paymentStatus =
                paymentPort.processPayment(finalAmount);

        return OrderResponse.builder()
                .orderId(saved.getId())
                .customerName(saved.getCustomerName())
                .originalAmount(request.amount())
                .discount(discount)
                .finalAmount(finalAmount)
                .paymentStatus(paymentStatus)
                .build();
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return repository.findAll()
                .stream()
                .map(order -> OrderResponse.builder()
                        .orderId(order.getId())
                        .customerName(order.getCustomerName())
                        .originalAmount(order.getOriginalAmount())
                        .discount(order.getOriginalAmount()
                                .subtract(order.getFinalAmount()))
                        .finalAmount(order.getFinalAmount())
                        .paymentStatus("Previously processed")
                        .build())
                .toList();
    }
}