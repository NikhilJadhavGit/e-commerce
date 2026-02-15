package com.nikhil.order.api.dto;


import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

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

