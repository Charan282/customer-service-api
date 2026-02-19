package com.integration.customer_service.service;
import com.integration.customer_service.exception.DuplicateRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.integration.customer_service.integration.ExternalIntegrationService;


import com.integration.customer_service.dto.CustomerRequest;
import com.integration.customer_service.entity.Customer;
import com.integration.customer_service.entity.ProcessedRequest;
import com.integration.customer_service.repository.CustomerRepository;
import com.integration.customer_service.repository.ProcessedRequestRepository;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final IdempotencyService idempotencyService;
    private final ExternalIntegrationService externalIntegrationService;


    @Transactional
    public Customer upsertCustomer(CustomerRequest request, String requestId) {

        // 1️⃣ Idempotency check
        if (idempotencyService.isDuplicate(requestId)) {
           throw new DuplicateRequestException("Duplicate request detected");
        }


        // 2️⃣ Check if customer exists
        Customer customer = customerRepository
                .findByExternalId(request.getExternalId())
                .orElse(new Customer());

        // 3️⃣ Set / Update fields
        customer.setExternalId(request.getExternalId());
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());

        // 🔁 Simulate external system call with retry
        externalIntegrationService.simulateExternalCall();



        // Generate integration key only if new
        if (customer.getIntegrationKey() == null) {
            customer.setIntegrationKey(UUID.randomUUID().toString());
        }

        Customer savedCustomer = customerRepository.save(customer);
        // Mark request as processed AFTER success
        idempotencyService.markProcessed(requestId);

        // 4️⃣ Store processed request
        return savedCustomer;
    }
}