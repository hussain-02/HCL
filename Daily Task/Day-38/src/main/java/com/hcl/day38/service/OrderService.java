package com.hcl.day38.service;

import com.hcl.day38.dto.OrderRequest;
import com.hcl.day38.dto.OrderResponse;
import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderRequest request);
    List<OrderResponse> getAllOrders();
}