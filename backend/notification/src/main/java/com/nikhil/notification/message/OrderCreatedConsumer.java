package com.nikhil.notification.message;


import com.nikhil.notification.event.OrderCreatedEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class OrderCreatedConsumer {

    @Bean
    public Consumer<OrderCreatedEvent> orderCreated() {
        return event -> {
            System.out.println("Received Order Event: " + event);

            // send email / sms / push notification
        };
    }
}

