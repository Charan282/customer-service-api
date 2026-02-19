package com.integration.customer_service.service;

import com.integration.customer_service.entity.Customer;
import com.integration.customer_service.event.CustomerEventProducer;
import com.integration.customer_service.exception.ValidationException;
import com.integration.customer_service.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final IdempotencyService idempotencyService;
    private final CustomerEventProducer eventProducer;

    public Customer upsertCustomer(Customer customer, String requestId) {

        if (idempotencyService.isDuplicate(requestId)) {
            throw new ValidationException("Duplicate request");
        }

        Customer savedCustomer = customerRepository
                .findByCustomerId(customer.getCustomerId())
                .map(existing -> {
                    existing.setName(customer.getName());
                    existing.setEmail(customer.getEmail());
                    existing.setAge(customer.getAge());
                    return saveWithRetry(existing);
                })
                .orElseGet(() -> saveWithRetry(customer));

        idempotencyService.markProcessed(requestId);
        eventProducer.publish(savedCustomer);

        return savedCustomer;
    }

    @Retryable(
            value = DataAccessException.class,
            maxAttempts = 3,
            backoff = @Backoff(delay = 2000)
    )
    public Customer saveWithRetry(Customer customer) {
        return customerRepository.save(customer);
    }

    @Recover
    public Customer recover(DataAccessException ex, Customer customer) {
        throw new RuntimeException("Database unavailable");
    }

    public Customer getCustomer(String customerId) {
        return customerRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new ValidationException("Customer not found"));
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public void deleteCustomer(String customerId) {
        customerRepository.delete(getCustomer(customerId));
    }
}
