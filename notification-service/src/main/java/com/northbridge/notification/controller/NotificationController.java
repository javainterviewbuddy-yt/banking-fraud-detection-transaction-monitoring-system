package com.northbridge.notification.controller;

import com.northbridge.notification.dto.NotificationRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private static final Logger log = LoggerFactory.getLogger(NotificationController.class);

    @PostMapping("/customer")
    public Map<String, Object> notifyCustomer(@RequestBody NotificationRequest request) {
        log.info("Customer notification sent customerId={} channel={} transactionId={}", request.getCustomerId(), request.getChannel(), request.getTransactionId());
        return Map.of("status", "SENT", "message", "Notification processed successfully");
    }

    @PostMapping("/analyst")
    public Map<String, Object> notifyAnalyst(@RequestBody NotificationRequest request) {
        log.info("Analyst notification sent message={}", request.getMessage());
        return Map.of("status", "SENT", "message", "Analyst notification processed successfully");
    }
}
