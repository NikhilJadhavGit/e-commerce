package com.nikhil.product.dto.response;


import java.math.BigDecimal;
import java.util.List;
import lombok.Data;

@Data
public class ProductSummaryResponse {

    private Long id;
    private String name;
    private BigDecimal price;
    private String currency;
    private boolean available;
    private List<String> images;




}

