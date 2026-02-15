package com.nikhil.order.api.dto;

import lombok.Data;

@Data
public class CartResponseDTO {
    private Long id;
    private Long productId;
    private int quantity;
}
