package com.nikhil.product.dto.response;


import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import lombok.Data;

@Data
public class ProductResponse {

    private Long id;
    private String name;
    private String description;

    private BigDecimal price;
    private String currency;
    private String category;

    private boolean available;

    private List<String> images;

    private Long version;

    private Instant createdAt;
    private Instant updatedAt;




}

