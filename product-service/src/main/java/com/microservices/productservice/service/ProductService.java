package com.microservices.productservice.service;

import java.util.List;
import com.microservices.productservice.model_dto.ProductRequest;
import com.microservices.productservice.model_dto.ProductResponse;

public interface ProductService {

	ProductResponse addProduct(ProductRequest productRequest);
	
	List<ProductResponse> getAllProducts();

	ProductResponse getProductById(Long id);

	void deleteProductById(Long id);
	
	 void reduceQuantity(long productId, long quantity);
}
