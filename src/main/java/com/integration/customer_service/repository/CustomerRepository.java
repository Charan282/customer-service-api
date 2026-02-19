package com.integration.customer_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.integration.customer_service.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByExternalId(String externalId);

}
