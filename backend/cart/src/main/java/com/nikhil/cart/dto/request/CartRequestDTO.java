package com.nikhil.cart.dto.request;

import lombok.Data;

@Data
public class CartRequestDTO {
    private Long productId;
    private int quantity;
}
