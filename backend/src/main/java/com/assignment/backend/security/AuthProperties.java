package com.assignment.backend.security;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "app.auth")
public record AuthProperties(@NotBlank String adminUsername, @NotBlank String adminPassword,
                             @NotBlank String userUsername, @NotBlank String userPassword,
                             @Min(1) long tokenTtlMinutes) {
}
