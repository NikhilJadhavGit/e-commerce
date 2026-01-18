package com.nikhil.product.dto.request;


import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class UpdateProductRequest {

    @Positive
    private BigDecimal price;

    @Pattern(regexp = "^[A-Z]{3}$")
    private String currency;

    private String description;

    private Boolean available;

    private String category;


}
