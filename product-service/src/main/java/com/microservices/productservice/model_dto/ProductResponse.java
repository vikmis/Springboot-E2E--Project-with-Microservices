package com.microservices.productservice.model_dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
	
	 private Long productId;  // ✅ include only if you want user to see this
	    private String productName;
	    private double price;
	    private long quantity;
	    private String description;

	    private ManufacturerDTO manufacturer;
	    private List<String> tags;
	    private List<SpecificationDTO> specifications;

}
