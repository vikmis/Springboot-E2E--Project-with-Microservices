package com.microservices.paymentservice.service;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.microservices.paymentservice.entity.Payment;
import com.microservices.paymentservice.model_dto.PaymentRequest;
import com.microservices.paymentservice.model_dto.PaymentResponse;
import com.microservices.paymentservice.repository.PaymentRepository;


@Service
public class PaymentServiceImpl implements PaymentService {
	
	@Autowired
	private PaymentRepository paymentRepository;
	  
	  @Override
	  @Transactional
	    public Long doPayment(PaymentRequest paymentRequest) {
	        Payment payment = Payment.builder()
	                .orderId(paymentRequest.getOrderId())
	                .amount(paymentRequest.getAmount())
	                .paymentMode(paymentRequest.getPaymentMode())
	                .referenceNumber(paymentRequest.getReferenceNumber())
	                .paymentDate(Instant.now())
	                .paymentStatus("SUCCESS")
	                .build();
	        
	        paymentRepository.save(payment);
	        return payment.getPaymentId();
	    }

	    @Override
	    @Transactional(readOnly = true)
	    public PaymentResponse getPaymentDetailsByOrderId(String orderId) {
	        Payment payment = paymentRepository.findByOrderId(orderId);
	        return PaymentResponse.builder()
	                .paymentId(payment.getPaymentId())
	                .orderId(payment.getOrderId())
	                .amount(payment.getAmount())
	                .paymentMode(payment.getPaymentMode())
	                .paymentDate(payment.getPaymentDate())
	                .paymentStatus(payment.getPaymentStatus())
	                .build();
	    }

}
