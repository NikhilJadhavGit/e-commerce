package com.nikhil.product.exception;

public class APIException extends RuntimeException {
    protected APIException(String message) {
        super(message);
    }
}
