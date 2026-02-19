package com.integration.customer_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.integration.customer_service.dto.CustomerRequest;
import com.integration.customer_service.entity.Customer;
import com.integration.customer_service.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<Customer> upsertCustomer(
        @RequestHeader("requestId") String requestId,
        @Valid @RequestBody CustomerRequest request) {

        Customer savedCustomer = customerService.upsertCustomer(request, requestId);
        return ResponseEntity.ok(savedCustomer);
    }
}
