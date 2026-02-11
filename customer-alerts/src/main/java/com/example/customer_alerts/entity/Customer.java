package com.example.customer_alerts.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @Builder @Entity @NoArgsConstructor @AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    public static <E extends Enum<E>> Enum<E> builder() {
        return null;
    }
}

