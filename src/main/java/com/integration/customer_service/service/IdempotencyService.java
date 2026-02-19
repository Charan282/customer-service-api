package com.integration.customer_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class IdempotencyService {

    private final StringRedisTemplate redisTemplate;

    public boolean isDuplicate(String requestId) {
        return redisTemplate.hasKey(requestId);
}

    public void markProcessed(String requestId) {
        redisTemplate.opsForValue().set(requestId, "PROCESSED", Duration.ofMinutes(10));
}

    }
}
