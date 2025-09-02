package com.microservices.orderservice.model_dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {
    private Long orderId;
    private Long productId;
    private int quantity;
    private double totalPrice;
    private String status;
}