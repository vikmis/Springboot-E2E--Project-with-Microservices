package com.microservices.orderservice.external.payment;


import java.time.Instant;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {

	private Long paymentId;
    private String orderId;
    private Instant paymentDate;
    private String paymentStatus;
    private PaymentMode paymentMode;
    private double amount;
}
