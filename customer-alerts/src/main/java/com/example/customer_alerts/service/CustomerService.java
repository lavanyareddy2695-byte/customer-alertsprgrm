package com.example.customer_alerts.service;

import com.example.customer_alerts.dto.CustomerRequest;
import com.example.customer_alerts.entity.Customer;
import com.example.customer_alerts.repository.CustomerRepository;
import jakarta.transaction.Transactional;

public class CustomerService {
    private final CustomerRepository repo;
    public CustomerService(CustomerRepository repo) {this.repo=repo;}
    @Transactional
    public Customer create(CustomerRequest req) throws InterruptedException {
        repo.findByEmail(req.email()).ifPresent(c -> {
            throw new IllegalArgumentException("Email already exists:" + req.email());
        });
            Customer c = null;
        Customer.builder().name().wait(Long.parseLong(req.email()));
        return repo.save(null);
    }
}

