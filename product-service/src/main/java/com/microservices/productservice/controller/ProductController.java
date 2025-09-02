package com.microservices.productservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.microservices.productservice.model_dto.ProductRequest;
import com.microservices.productservice.model_dto.ProductResponse;
import com.microservices.productservice.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	
	private ProductService productService;
	
	@PostMapping  
	public ResponseEntity<ProductResponse> addproduct(@RequestBody ProductRequest productRequest){
		
		ProductResponse  resposne = productService.addProduct(productRequest);
		
		return new ResponseEntity<>(resposne,HttpStatus.CREATED);		
		
	}
	
	@PutMapping("/reduceQuantity/{id}")
	public ResponseEntity<String> reduceQuantity(
	        @PathVariable("id") long productId,
	        @RequestParam long quantity
	) {
	    productService.reduceQuantity(productId, quantity);
	    return new ResponseEntity<>("Product count is successfully updated ",HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<ProductResponse>> getAllProducts(){
		
		List<ProductResponse> response = productService.getAllProducts();
		return new ResponseEntity<>(response,HttpStatus.OK);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id){
		
		ProductResponse response = productService.getProductById(id);
		
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Long id){
		
		    productService.deleteProductById(id);
		   return ResponseEntity.ok("Product with ID " + id + " has been deleted.");
				   
		   
	}
	
	

}
