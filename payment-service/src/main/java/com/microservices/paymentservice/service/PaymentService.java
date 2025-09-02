package com.microservices.paymentservice.service;

import com.microservices.paymentservice.model_dto.PaymentRequest;
import com.microservices.paymentservice.model_dto.PaymentResponse;

public interface PaymentService {

	  Long doPayment(PaymentRequest paymentRequest);
	    PaymentResponse getPaymentDetailsByOrderId(String orderId);
}
