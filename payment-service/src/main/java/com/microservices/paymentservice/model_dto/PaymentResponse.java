package com.microservices.paymentservice.model_dto;

import java.time.Instant;
import lombok.*;

import com.microservices.paymentservice.enums.PaymentMode;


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
