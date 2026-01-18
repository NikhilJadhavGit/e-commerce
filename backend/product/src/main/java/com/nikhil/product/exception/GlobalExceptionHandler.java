package com.nikhil.product.exception;

import com.nikhil.product.dto.error.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler  {
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException exception, HttpServletRequest request){
        return buildErrorResponse(exception, HttpStatus.BAD_REQUEST, request);
    }
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> handleConflictException(ConflictException exception,HttpServletRequest request){
        return buildErrorResponse(exception, HttpStatus.CONFLICT, request);
    }
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(NotFoundException exception, HttpServletRequest request){
        return buildErrorResponse(exception, HttpStatus.NOT_FOUND, request);
    }
    @ExceptionHandler(APIException.class)
    public ResponseEntity<ErrorResponse> handleAPIException(APIException exception,HttpServletRequest request){
        return buildErrorResponse(exception, HttpStatus.INTERNAL_SERVER_ERROR, request);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception exception, HttpServletRequest request){
        return buildErrorResponse(exception, HttpStatus.INTERNAL_SERVER_ERROR, request);
    }

    ResponseEntity<ErrorResponse> buildErrorResponse(Exception exception, HttpStatus status,  HttpServletRequest request){
        ErrorResponse response = new ErrorResponse();
        response.setTimestamp(Instant.now());
        response.setStatus(status.value());
        response.setError(status.getReasonPhrase());
        response.setMessage(exception.getMessage());
        response.setPath(request.getRequestURI());
        return ResponseEntity.status(status).body(response);
    }
}
