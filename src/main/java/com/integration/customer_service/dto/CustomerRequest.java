package com.integration.customer_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerRequest {
    @NotBlank
    private String externalId;

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    // getters/setters
}
