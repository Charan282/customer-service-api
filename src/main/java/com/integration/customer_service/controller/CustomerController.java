package com.integration.customer_service.controller;

import com.integration.customer_service.entity.Customer;
import com.integration.customer_service.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/upsert")
    public ResponseEntity<Customer> upsert(
            @RequestHeader("X-Request-Id") String requestId,
            @Valid @RequestBody Customer customer) {

        return ResponseEntity.ok(
                customerService.upsertCustomer(customer, requestId)
        );
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<Customer> get(@PathVariable String customerId) {
        return ResponseEntity.ok(customerService.getCustomer(customerId));
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAll() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> delete(@PathVariable String customerId) {
        customerService.deleteCustomer(customerId);
        return ResponseEntity.noContent().build();
    }
}
