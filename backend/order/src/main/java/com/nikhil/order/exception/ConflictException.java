package com.nikhil.order.exception;

public class ConflictException extends APIException{
    public ConflictException(String message) {
        super(message);
    }
}
