package com.techverito.ems.service.impl;

import com.techverito.ems.dto.DepartmentRequest;
import com.techverito.ems.dto.DepartmentResponse;
import com.techverito.ems.entity.Department;
import com.techverito.ems.exception.ResourceNotFoundException;
import com.techverito.ems.mapper.EmployeeMapper;
import com.techverito.ems.repository.DepartmentRepository;
import com.techverito.ems.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> findAll() {
        return departmentRepository.findAll().stream()
                .map(EmployeeMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse findById(Long id) {
        return EmployeeMapper.toResponse(getDepartmentOrThrow(id));
    }

    @Override
    public DepartmentResponse create(DepartmentRequest request) {
        departmentRepository.findByNameIgnoreCase(request.name()).ifPresent(existing -> {
            throw new IllegalArgumentException("A department named '" + request.name() + "' already exists");
        });

        Department department = Department.builder()
                .name(request.name())
                .description(request.description())
                .build();

        return EmployeeMapper.toResponse(departmentRepository.save(department));
    }

    @Override
    public void delete(Long id) {
        Department department = getDepartmentOrThrow(id);
        departmentRepository.delete(department);
    }

    private Department getDepartmentOrThrow(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }
}
