package com.nikhil.product.dto.request;


import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateProductRequest {

    @NotBlank
    private String name;

    @Size(max = 1000)
    private String description;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotBlank
    @Pattern(regexp = "^[A-Z]{3}$")
    private String currency; // ISO-4217

    @NotBlank
    private String category;

    private boolean available = true;

}

