package com.microservices.orderservice.external.payment;


import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {
	private String orderId;          // keep as String to match payment-service
    private double amount;
    private PaymentMode paymentMode;
    private String referenceNumber;
}
