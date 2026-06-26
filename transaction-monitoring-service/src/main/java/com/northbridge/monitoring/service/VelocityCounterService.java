package com.northbridge.monitoring.service;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class VelocityCounterService {
    private final Map<String, CounterWindow> counterMap = new ConcurrentHashMap<>();

    public int incrementAndGet(String customerId) {
        long now = Instant.now().getEpochSecond();
        CounterWindow window = counterMap.compute(customerId, (key, old) -> {
            if (old == null || now - old.windowStartEpochSecond > 60) {
                return new CounterWindow(now, 1);
            }
            old.count++;
            return old;
        });
        return window.count;
    }

    private static class CounterWindow {
        private long windowStartEpochSecond;
        private int count;

        private CounterWindow(long windowStartEpochSecond, int count) {
            this.windowStartEpochSecond = windowStartEpochSecond;
            this.count = count;
        }
    }
}
