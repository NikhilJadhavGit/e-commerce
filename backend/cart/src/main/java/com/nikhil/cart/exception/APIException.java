package com.nikhil.cart.exception;

public class APIException extends RuntimeException {
    protected APIException(String message) {
        super(message);
    }
}
