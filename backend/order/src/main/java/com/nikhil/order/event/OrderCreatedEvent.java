package com.nikhil.order.event;

import java.math.BigDecimal;

public record OrderCreatedEvent(
        Long orderId,
        String userId,
        BigDecimal totalAmount,
        String currency
) {}

