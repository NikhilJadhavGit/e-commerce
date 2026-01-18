package com.nikhil.product.exception;

public class BadRequestException extends APIException{
    public BadRequestException(String message) {
        super(message);
    }
}
