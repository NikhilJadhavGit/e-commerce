package com.nikhil.cart.dto.response;

import lombok.Data;

@Data
public class CartResponseDTO {
    private Long id;
    private Long productId;
    private int quantity;
}
