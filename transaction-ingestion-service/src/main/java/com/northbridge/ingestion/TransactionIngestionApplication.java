package com.northbridge.ingestion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class TransactionIngestionApplication {
    public static void main(String[] args) {
        SpringApplication.run(TransactionIngestionApplication.class, args);
    }

    @Bean
    RestTemplate restTemplate() { return new RestTemplate(); }
}
