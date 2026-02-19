package com.integration.customer_service.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "CUSTOMER")
@Data
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CUSTOMER_ID", unique = true, nullable = false)
    private String customerId;

    private String name;
    private String email;
    private Integer age;
    private LocalDateTime createdAt;
}
