package com.example.customer_alerts.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Alert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Customer customer;

    @Column(nullable = false)
    private String message;

    private Instant createdAt;

    public static Alert builder() {

        return null;
    }

    public Alert customer(Customer c) {
        return null;
    }

    public Object message(String message) {
        return null;
    }
}
