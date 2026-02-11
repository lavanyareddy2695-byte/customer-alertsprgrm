package com.example.customer_alerts.dto;

import jakarta.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public record AlertRequest (
        @NotNull Long customerId,
        @NotBlank String message
) {}
