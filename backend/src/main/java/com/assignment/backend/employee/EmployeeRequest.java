package com.assignment.backend.employee;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Email @Size(max = 254) String email,
        @NotBlank @Pattern(regexp = "\\+?[1-9]\\d{9,14}", message = "must be a valid phone number") String mobileNumber,
        @NotBlank @Size(max = 100) String department,
        @NotBlank @Size(max = 100) String designation,
        @NotNull @DecimalMin(value = "0.0", inclusive = false, message = "must be greater than zero")
        @Digits(integer = 10, fraction = 2) BigDecimal salary,
        @NotNull LocalDate joiningDate,
        @NotNull EmployeeStatus status
) {
}
