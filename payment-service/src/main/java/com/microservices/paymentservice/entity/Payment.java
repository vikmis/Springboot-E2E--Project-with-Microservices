package com.microservices.paymentservice.entity;

import java.time.Instant;

import com.microservices.paymentservice.enums.PaymentMode;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;


@Entity
@Table(name = "PAYMENT_DETAILS") 
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Payment {	
	
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long paymentId;
	    
	    private String orderId;
	    private Instant paymentDate;
	    private String referenceNumber;
	    private double amount;
	    
	    @Enumerated(EnumType.STRING)
	    private PaymentMode paymentMode;
	    
	    private String paymentStatus;
}
