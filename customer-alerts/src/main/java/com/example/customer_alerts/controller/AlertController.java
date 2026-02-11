package com.example.customer_alerts.controller;


import com.example.customer_alerts.dto.AlertRequest;
import com.example.customer_alerts.entity.Alert;
import com.example.customer_alerts.repository.AlertRepository;
import com.example.customer_alerts.service.AlertService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {
    private final AlertService service;
    private final AlertRepository repo;

    public AlertController(AlertService service, AlertRepository repo) {
        this.service = service;
        this.repo = repo;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Alert create(@Valid @RequestBody AlertRequest req) throws InterruptedException {
        return service.create(req);
    }
    @GetMapping
    public List<Alert> all() {return repo.findAll();}

}
