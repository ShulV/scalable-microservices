package ru.shulpov.calculationmicroservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class IdempotencyService {

    private static final Duration TTL = Duration.ofDays(7);
    private static final String KEY_PREFIX = "idempotency:";

    private final StringRedisTemplate stringRedisTemplate;

    public boolean tryMarkProcessed(String id) {
        String key = buildKey(id);
        Boolean success = stringRedisTemplate.opsForValue().setIfAbsent(key, "processed", TTL);
        return Boolean.TRUE.equals(success);
    }

    private String buildKey(String id) {
        return KEY_PREFIX + id;
    }
}