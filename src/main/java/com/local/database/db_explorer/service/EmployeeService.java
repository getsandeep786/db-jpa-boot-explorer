package com.local.database.db_explorer.service;

import com.local.database.db_explorer.dto.EmployeeDTO;
import com.local.database.db_explorer.model.entity.Department;
import com.local.database.db_explorer.model.entity.Employee;
import com.local.database.db_explorer.repository.DepartmentRepository;
import com.local.database.db_explorer.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setHireDate(dto.getHireDate());
        employee.setCreatedAt(dto.getCreatedAt());
        if (dto.getDepartmentId() != null) {
            Department department = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            employee.setDepartment(department);
        }
        employee = employeeRepository.save(employee);
        dto.setId(employee.getId());
        return dto;
    }
}
