package com.techverito.ems.service;

import com.techverito.ems.dto.DepartmentRequest;
import com.techverito.ems.dto.DepartmentResponse;

import java.util.List;

public interface DepartmentService {
    List<DepartmentResponse> findAll();

    DepartmentResponse findById(Long id);

    DepartmentResponse create(DepartmentRequest request);

    void delete(Long id);
}
