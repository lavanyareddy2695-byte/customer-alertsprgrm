package com.example.customer_alerts.controller;

import com.example.customer_alerts.dto.CustomerRequest;
import com.example.customer_alerts.entity.Customer;
import com.example.customer_alerts.repository.CustomerRepository;
import com.example.customer_alerts.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService service;
    private final CustomerRepository repo;

    public CustomerController(CustomerService service, CustomerRepository repo) {
        this.service = service;
        this.repo = repo;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer create(@Valid @RequestBody CustomerRequest req) throws InterruptedException {
        return service.create(req);
    }
    @GetMapping
    public List<Customer> all() {return repo.findAll();
    }
}
