package com.microservices.orderservice.external.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
	
	private Long productId;
    private String productName;
    private Double price;
    private Long quantity;

}
