package com.techverito.ems.mapper;

import com.techverito.ems.dto.DepartmentResponse;
import com.techverito.ems.dto.EmployeeResponse;
import com.techverito.ems.entity.Department;
import com.techverito.ems.entity.Employee;

public final class EmployeeMapper {

    private EmployeeMapper() {
    }

    public static EmployeeResponse toResponse(Employee employee) {
        Department department = employee.getDepartment();
        Employee manager = employee.getManager();

        return new EmployeeResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getPhoneNumber(),
                employee.getJobTitle(),
                employee.getHireDate(),
                employee.getSalary(),
                department != null ? department.getId() : null,
                department != null ? department.getName() : null,
                manager != null ? manager.getId() : null,
                manager != null ? manager.getFirstName() + " " + manager.getLastName() : null
        );
    }

    public static DepartmentResponse toResponse(Department department) {
        return new DepartmentResponse(department.getId(), department.getName(), department.getDescription());
    }
}
