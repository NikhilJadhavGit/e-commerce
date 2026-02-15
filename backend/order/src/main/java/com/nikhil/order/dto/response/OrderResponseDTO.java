package com.nikhil.order.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data
public class OrderResponseDTO {
    private Long orderId;
    private String status;
    private BigDecimal totalAmount;
    private String currency;
    private Instant createdAt;
    private List<OrderItemResponseDTO> items;
}

