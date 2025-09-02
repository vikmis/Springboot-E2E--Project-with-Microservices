package com.microservices.orderservice.external.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.microservices.orderservice.config.FeignConfig;
import com.microservices.orderservice.external.response.ProductResponse;

@FeignClient(name = "product-service" , configuration = FeignConfig.class)
public interface ProductServiceClient {
	
	// Calls: GET http://<product-service>/products/{id}
	  @GetMapping("/product/{id}")
	    ProductResponse getProduct(@PathVariable("id") Long id);
	 
	// Calls: PUT http://<product-service>/products/reduceQuantity/{id}?quantity=...
	  @PutMapping("/product/reduceQuantity/{id}")
	    ResponseEntity<String> reduceQuantity(
	        @PathVariable("id") long productId,
	        @RequestParam long quantity
	    );
}
