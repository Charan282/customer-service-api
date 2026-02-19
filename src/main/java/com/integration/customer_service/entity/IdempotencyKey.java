package com.integration.customer_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.redis.core.RedisHash;

import java.time.LocalDateTime;

@Entity
@Table(name = "IDEMPOTENCY_KEY")
@Data
@NoArgsConstructor
@AllArgsConstructor
@RedisHash("idempotency")
public class IdempotencyKey {

    @Id
    private String requestId;

    private LocalDateTime processedAt;
}
