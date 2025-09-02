package com.microservices.productservice.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.microservices.productservice.model_dto.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler  {
	
	 @ExceptionHandler(ProductServiceException.class)
	    public ResponseEntity<ErrorResponse> handleProductServiceException(ProductServiceException ex, HttpServletRequest request) {

	        ErrorResponse errorResponse = ErrorResponse.builder()
	                .message(ex.getMessage())
	                .errorCode(ex.getErrorCode())
	                .timestamp(LocalDateTime.now())
	                .path(request.getRequestURI())
	                .build();

	        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
	        
	        
	        
	    }

	// (Optional) Generic fallback for uncaught exceptions
	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex, HttpServletRequest request) {
	        ErrorResponse errorResponse = ErrorResponse.builder()
	                .message("Something went wrong")
	                .errorCode("INTERNAL_ERROR")
	                .timestamp(LocalDateTime.now())
	                .path(request.getRequestURI())
	                .build();

	        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
}
