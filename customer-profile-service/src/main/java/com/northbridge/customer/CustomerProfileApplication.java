package com.northbridge.customer;

import com.northbridge.customer.entity.CustomerProfile;
import com.northbridge.customer.repository.CustomerProfileRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerProfileApplication {
    public static void main(String[] args) {
        SpringApplication.run(CustomerProfileApplication.class, args);
    }

    @Bean
    CommandLineRunner seed(CustomerProfileRepository repository) {
        return args -> {
            if (repository.findByCustomerId("CUST1001").isEmpty()) {
                CustomerProfile customer = new CustomerProfile();
                customer.setCustomerId("CUST1001");
                customer.setCustomerName("Aarav Mehta");
                customer.setAccountNumber("ACC998877");
                customer.setCustomerSegment("PREMIUM");
                customer.setKycStatus("VERIFIED");
                customer.setHomeCountry("Australia");
                customer.setRiskCategory("MEDIUM");
                customer.setRegisteredMobile("+61000000001");
                customer.setRegisteredEmail("aarav@example.com");
                customer.setStatus("ACTIVE");
                repository.save(customer);
            }
        };
    }
}
