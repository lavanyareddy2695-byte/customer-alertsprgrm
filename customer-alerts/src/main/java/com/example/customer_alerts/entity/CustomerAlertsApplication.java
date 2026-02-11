package com.example.customer_alerts.entity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CustomerAlertsApplication {

	public static void main(String[] args) {
		SpringApplication.run(Customer.class, args);
	}

}
