package com.microservices.orderservice.exception;

import lombok.*;

@Data
public class OrderServiceException extends RuntimeException {
    private String errorCode;

    public OrderServiceException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public OrderServiceException(String message, String errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }
}