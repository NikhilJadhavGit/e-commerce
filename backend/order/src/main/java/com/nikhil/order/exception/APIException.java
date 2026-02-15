package com.nikhil.order.exception;

public class APIException extends RuntimeException {
    protected APIException(String message) {
        super(message);
    }
}
