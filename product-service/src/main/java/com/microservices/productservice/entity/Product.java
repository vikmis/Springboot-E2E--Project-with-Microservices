package com.microservices.productservice.entity;

import java.util.List;

import com.microservices.productservice.model_dto.ManufacturerDTO;
import com.microservices.productservice.model_dto.ProductRequest;
import com.microservices.productservice.model_dto.SpecificationDTO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long productId;
	
	 @Column(name = "PRODUCT_NAME")
	private String productName;
	
	 @Column(name = "PRICE")
	private double price;
	 
	 @Column(name = "QUANTITY")
	    private long quantity;
	 
	 @Column(name = "DESCRIPTION")
	private String description;
	
	
	@Embedded
	private  Manufacturer manufacturer;
	
	@ElementCollection
	private List<String> tags;

	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name="product_id")
	private List<Specification> specifications ;

}
