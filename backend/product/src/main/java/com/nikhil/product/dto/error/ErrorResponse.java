package com.nikhil.product.dto.error;


import lombok.Data;

import java.time.Instant;

@Data
public class ErrorResponse {

    private Instant timestamp;
    private int status;
    private String error;
    private String message;
    private String path;

    // getters & setters
}

