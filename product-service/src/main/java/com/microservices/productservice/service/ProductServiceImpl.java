package com.microservices.productservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservices.productservice.entity.Manufacturer;
import com.microservices.productservice.entity.Product;
import com.microservices.productservice.repo.ProductRepository;

import jakarta.transaction.Transactional;

import com.microservices.productservice.exception.ProductServiceException;
import com.microservices.productservice.model_dto.ManufacturerDTO;
import com.microservices.productservice.model_dto.ProductRequest;
import com.microservices.productservice.model_dto.ProductResponse;
import com.microservices.productservice.model_dto.SpecificationDTO;

import lombok.extern.slf4j.Slf4j;

import com.microservices.productservice.entity.Specification;

@Service
@Slf4j 
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	
	@Override
	public ProductResponse addProduct(ProductRequest productRequest) {
		
		 log.info("Received request to add product: {}", productRequest.getProductName());
		
		try {
			
			// Convert ManufacturerDTO to Manufacturer using builder
			
			
			Manufacturer manufacturer = Manufacturer.builder()
			.name(productRequest.getManufacturerDto().getName())
			.country(productRequest.getManufacturerDto().getCountry())
			.build();
			
			
			
			 // Convert SpecificationDTO list to Specification entity list
			
			
			
			List<Specification> specifications = productRequest.getSpecificationsDto()
				    .stream()
				    .map(dto -> Specification.builder()
				        .key(dto.getKey())
				        .value(dto.getValue())
				        .build())
				    .collect(Collectors.toList());
			
			
			
			
			
			
			 // Convert DTO → Entity using Builder
			
			
			
			Product product =Product.builder()
			.productName(productRequest.getProductName())
			.price(productRequest.getPrice())
	        .quantity(productRequest.getQuantity())
	        .description(productRequest.getDescription())
	        .manufacturer(manufacturer)
	        .tags(productRequest.getTags())
	        .specifications(specifications)
	        .build();
			
			
			
			 // Save Entity
			
	        Product savedProduct = productRepository.save(product);
	        log.info("Product saved successfully with ID: {}", savedProduct.getProductId());
	        
	        
	        // Convert Entity → Response DTO using Builder
	        
	        
	       ProductResponse response = mapToProductResponse(savedProduct);
	        
	        return response;
		}catch (Exception e) {
			  log.error("Failed to add product", e);
	            throw new ProductServiceException("Failed to add product", "ADD_PRODUCT_FAILED", e);
		}
		
		
		 
	}
	
	
	


	@Override
	public List<ProductResponse> getAllProducts() {
		log.info("Fetching all products from the database...");
		try {
			List<ProductResponse> response = productRepository.findAll()
					.stream()
					.map(this::mapToProductResponse)
					.collect(Collectors.toList());
					
					return response;
		}catch (Exception e) {
			  log.error("Failed to fetch products", e);
	            throw new ProductServiceException("Failed to fetch products", "FETCH_ALL_FAILED", e);
		}
		
	}


	@Override
	public ProductResponse getProductById(Long id) {
		
		   log.info("Fetching product with ID: {}", id);
		   
		  Product product = productRepository.findById(id)
		   .orElseThrow(() ->  new ProductServiceException(
                   "Product with ID " + id + " not found",
                   "PRODUCT_NOT_FOUND"));
		   
		  ProductResponse response = mapToProductResponse(product);
		return response;
	}



	@Override
	public void deleteProductById(Long id) {
	
		if(!productRepository.existsById(id)) {
			
			 throw new ProductServiceException(
	                    "Product with ID " + id + " not found",
	                    "PRODUCT_NOT_FOUND");
	        }
		try {
			
			 productRepository.deleteById(id);
			    log.info("Product with ID {} has been deleted", id);
		}catch (Exception e) {
			 log.error("Failed to delete product", e);
	            throw new ProductServiceException("Failed to delete product", "DELETE_FAILED", e);
		}
	}
		 @Transactional		 
		public void reduceQuantity(long productId, long quantity) {
			 log.info("Reduce Quantity {} for Id: {}", quantity,productId);

		        Product product
		                = productRepository.findById(productId)
		                .orElseThrow(() -> new ProductServiceException(
		                        "Product with given Id not found",
		                        "PRODUCT_NOT_FOUND"
		                ));

		        if(product.getQuantity() < quantity) {
		            throw new ProductServiceException(
		                    "Product does not have sufficient Quantity",
		                    "INSUFFICIENT_QUANTITY"
		            );
		        }

		        product.setQuantity(product.getQuantity() - quantity);
		        productRepository.save(product);
		        log.info("Product Quantity updated Successfully");
		    }
	
	
	
	private ProductResponse mapToProductResponse(Product product) {
		
		 ProductResponse response = ProductResponse.builder()
				 .productId(product.getProductId())
	                .productName(product.getProductName())
	                .price(product.getPrice())
	                .quantity(product.getQuantity())
	                .description(product.getDescription())
	                .manufacturer(ManufacturerDTO.builder()
	                        .name(product.getManufacturer().getName())
	                        .country(product.getManufacturer().getCountry())
	                        .build())
	                .tags(product.getTags())
	                .specifications(product.getSpecifications().stream()
	                        .map(spec -> SpecificationDTO.builder()
	                                .key(spec.getKey())
	                                .value(spec.getValue())
	                                .build())
	                        .collect(Collectors.toList()))
	                .build();
		 
		 return response;
	}





	

}
