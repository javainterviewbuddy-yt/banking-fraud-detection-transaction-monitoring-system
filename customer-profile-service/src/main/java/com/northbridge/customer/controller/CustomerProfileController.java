package com.northbridge.customer.controller;

import com.northbridge.customer.entity.CustomerProfile;
import com.northbridge.customer.repository.CustomerProfileRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerProfileController {
    private final CustomerProfileRepository repository;

    public CustomerProfileController(CustomerProfileRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public CustomerProfile create(@RequestBody CustomerProfile customerProfile) {
        return repository.save(customerProfile);
    }

    @GetMapping("/{customerId}")
    public CustomerProfile getCustomer(@PathVariable String customerId) {
        return repository.findByCustomerId(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @GetMapping("/{customerId}/risk-profile")
    public CustomerProfile getRiskProfile(@PathVariable String customerId) {
        return getCustomer(customerId);
    }

    @PutMapping("/{customerId}/risk-category")
    public CustomerProfile updateRiskCategory(@PathVariable String customerId, @RequestParam String riskCategory) {
        CustomerProfile profile = getCustomer(customerId);
        profile.setRiskCategory(riskCategory);
        return repository.save(profile);
    }

    @GetMapping
    public List<CustomerProfile> getAll() {
        return repository.findAll();
    }
}
