package com.integration.customer_service.event;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class CustomerEventConsumer {

    @KafkaListener(topics = "customer-events", groupId = "customer-group")
    public void consume(CustomerEvent event) {
        System.out.println("Consumed event: " + event);
    }
}
