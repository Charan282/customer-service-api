package com.integration.customer_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

import static org.springframework.data.redis.core.RedisCommand.TTL;

@Service
@RequiredArgsConstructor
public class IdempotencyService {

    private final StringRedisTemplate redisTemplate;

    public boolean isDuplicate(String requestId) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(requestId));
    }

    public void markProcessed(String requestId) {
        redisTemplate.opsForValue()
                .set(requestId, "PROCESSED", TTL.ordinal());
    }
}
