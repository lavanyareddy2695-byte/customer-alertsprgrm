package com.example.customer_alerts.repository;

import com.example.customer_alerts.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRepository extends JpaRepository<Alert, Long> {
}
