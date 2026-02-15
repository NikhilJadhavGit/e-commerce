package com.nikhil.order.message;

import com.nikhil.order.event.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderEventPublisher {

    private final StreamBridge streamBridge;

    public void publish(OrderCreatedEvent event) {
        streamBridge.send("orderCreated-out-0", event);
    }
}
