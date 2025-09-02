package com.microservices.orderservice.external.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.microservices.orderservice.external.payment.PaymentRequest;
import com.microservices.orderservice.external.payment.PaymentResponse;


@FeignClient(  name = "payment-service",            // same logical name you register/run with
    path = "/payment"    )
public interface PaymentServiceClient {
	
	@PostMapping
	Long doPayment(@RequestBody PaymentRequest paymentRequest);
	
	 @GetMapping("/order/{orderId}")
	 PaymentResponse  getPaymentDetailsByOrderId(
            @PathVariable String orderId);

}
