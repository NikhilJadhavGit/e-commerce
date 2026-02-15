package com.nikhil.notification.event;

import java.math.BigDecimal;

public record OrderCreatedEvent(
        Long orderId,
        String userId,
        BigDecimal totalAmount,
        String currency
) {}
