package com.integration.customer_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerEvent {
    private String customerId;
    private String action;
    private LocalDateTime timestamp;
}
