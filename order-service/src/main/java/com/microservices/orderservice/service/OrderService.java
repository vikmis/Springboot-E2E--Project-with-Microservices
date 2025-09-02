package com.microservices.orderservice.service;

import java.util.List;
import com.microservices.orderservice.model_dto.OrderRequest;
import com.microservices.orderservice.model_dto.OrderResponse;

public interface OrderService {
    OrderResponse placeOrder(OrderRequest orderRequest);
    List<OrderResponse> getAllOrders();
    OrderResponse getOrderById(Long id);
    void deleteOrderById(Long id);
}