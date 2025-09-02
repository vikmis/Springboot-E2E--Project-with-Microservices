package com.microservices.productservice.model_dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
	
	    private String productName;
	    private double price;
	    private long quantity;
	    private String description;

	    @JsonProperty("manufacturer") 
	    private ManufacturerDTO manufacturerDto;
	    private List<String> tags;
	    @JsonProperty("specifications") 
	    private List<SpecificationDTO> specificationsDto;
		

}
