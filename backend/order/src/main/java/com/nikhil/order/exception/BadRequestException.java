package com.nikhil.order.exception;

public class BadRequestException extends APIException{
    public BadRequestException(String message) {
        super(message);
    }
}
