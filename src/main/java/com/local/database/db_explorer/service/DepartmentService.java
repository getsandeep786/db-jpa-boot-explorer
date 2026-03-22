package com.local.database.db_explorer.service;

import com.local.database.db_explorer.dto.DepartmentDTO;
import com.local.database.db_explorer.model.entity.Department;
import com.local.database.db_explorer.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Transactional(readOnly = true)
    public DepartmentDTO getDepartmentWithEmployees(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        DepartmentDTO dto = new DepartmentDTO();
        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setEmployeeIds(department.getEmployees().stream()
                .map(employee -> employee.getId())
                .collect(Collectors.toList()));
        return dto;
    }
}