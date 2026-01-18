package com.nikhil.product.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddProductImageRequest {

    @NotBlank
    private String imageUrl;

    // getters & setters
}
