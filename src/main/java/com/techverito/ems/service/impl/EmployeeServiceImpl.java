package com.techverito.ems.service.impl;

import com.techverito.ems.dto.EmployeeRequest;
import com.techverito.ems.dto.EmployeeResponse;
import com.techverito.ems.entity.Department;
import com.techverito.ems.entity.Employee;
import com.techverito.ems.exception.ResourceNotFoundException;
import com.techverito.ems.mapper.EmployeeMapper;
import com.techverito.ems.repository.DepartmentRepository;
import com.techverito.ems.repository.EmployeeRepository;
import com.techverito.ems.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponse> findAll() {
        return employeeRepository.findAll().stream()
                .map(EmployeeMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse findById(Long id) {
        return EmployeeMapper.toResponse(getEmployeeOrThrow(id));
    }

    @Override
    public EmployeeResponse create(EmployeeRequest request) {
        employeeRepository.findByEmailIgnoreCase(request.email()).ifPresent(existing -> {
            throw new IllegalArgumentException("An employee with email '" + request.email() + "' already exists");
        });

        Employee employee = Employee.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .jobTitle(request.jobTitle())
                .hireDate(request.hireDate())
                .salary(request.salary())
                .department(resolveDepartment(request.departmentId()))
                .manager(resolveManager(request.managerId()))
                .build();

        return EmployeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee employee = getEmployeeOrThrow(id);

        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setEmail(request.email());
        employee.setPhoneNumber(request.phoneNumber());
        employee.setJobTitle(request.jobTitle());
        employee.setHireDate(request.hireDate());
        employee.setSalary(request.salary());
        employee.setDepartment(resolveDepartment(request.departmentId()));
        employee.setManager(resolveManager(request.managerId()));

        return EmployeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    public void delete(Long id) {
        Employee employee = getEmployeeOrThrow(id);
        employeeRepository.delete(employee);
    }

    private Employee getEmployeeOrThrow(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    private Department resolveDepartment(Long departmentId) {
        if (departmentId == null) {
            return null;
        }
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));
    }

    private Employee resolveManager(Long managerId) {
        if (managerId == null) {
            return null;
        }
        return employeeRepository.findById(managerId)
                .orElseThrow(() -> new ResourceNotFoundException("Manager not found with id: " + managerId));
    }
}
