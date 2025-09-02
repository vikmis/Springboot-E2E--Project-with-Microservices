package com.microservices.productservice.exception;

import lombok.Data;

@Data
public class ProductServiceException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	private String errorCode;
	
	// Constructor with message only
    public ProductServiceException(String message) {
        super(message);
        this.errorCode = null;
    }

    // Constructor with message and cause
    public ProductServiceException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = null;
    }
    
    // Constructor with message and errorCode
    public ProductServiceException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    // Constructor with message, errorCode and cause
    public ProductServiceException(String message, String errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }


}
