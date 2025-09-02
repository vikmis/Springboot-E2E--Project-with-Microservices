package com.microservices.paymentservice.model_dto;

import com.microservices.paymentservice.enums.PaymentMode;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class PaymentRequest {
	
	  private String orderId;
	    private double amount;
	    private PaymentMode paymentMode;
	    private String referenceNumber;

}
