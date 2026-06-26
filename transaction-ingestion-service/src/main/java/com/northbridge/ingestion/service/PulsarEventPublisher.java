package com.northbridge.ingestion.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class PulsarEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(PulsarEventPublisher.class);

    public void publish(String topic, Object payload) {
        // Prototype implementation. In real project, Apache Pulsar client publishes this payload to the topic.
        log.info("Publishing event to Pulsar topic={} payload={}", topic, payload);
    }
}
