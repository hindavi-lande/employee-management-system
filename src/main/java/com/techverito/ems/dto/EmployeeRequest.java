package com.techverito.ems.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotBlank @Email String email,
        String phoneNumber,
        String jobTitle,
        @NotNull LocalDate hireDate,
        @PositiveOrZero BigDecimal salary,
        Long departmentId,
        Long managerId
) {
}
