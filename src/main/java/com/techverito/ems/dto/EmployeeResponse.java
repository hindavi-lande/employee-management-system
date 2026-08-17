package com.techverito.ems.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String jobTitle,
        LocalDate hireDate,
        BigDecimal salary,
        Long departmentId,
        String departmentName,
        Long managerId,
        String managerName
) {
}
