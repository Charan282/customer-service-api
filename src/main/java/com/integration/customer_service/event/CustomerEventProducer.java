package com.integration.customer_service.event;

import com.integration.customer_service.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CustomerEventProducer {

    private static final String TOPIC = "customer-events";
    private final KafkaTemplate<String, CustomerEvent> kafkaTemplate;

    public void publish(Customer customer) {
        kafkaTemplate.send(
                TOPIC,
                new CustomerEvent(customer.getCustomerId(), "UPSERT", LocalDateTime.now())
        );
    }
}
