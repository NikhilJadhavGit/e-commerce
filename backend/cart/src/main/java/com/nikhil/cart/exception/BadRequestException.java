package com.nikhil.cart.exception;

public class BadRequestException extends APIException{
    public BadRequestException(String message) {
        super(message);
    }
}
