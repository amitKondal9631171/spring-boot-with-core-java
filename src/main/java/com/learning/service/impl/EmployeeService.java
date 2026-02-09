package com.learning.service.impl;


import com.learning.entity.ManyToOne.Department;
import com.learning.entity.ManyToOne.Employee;
import com.learning.entity.ManyToOne.EmployeeDTO;
import com.learning.repository.impl.DepartmentRepository;
import com.learning.repository.impl.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final AuditService auditService;
    public EmployeeService(EmployeeRepository employeeRepository,
                           DepartmentRepository departmentRepository,
                           AuditService auditService) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.auditService = auditService;
    }


    public Employee createEmployee(Employee employee, Long departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        employee.setDepartment(department);

        auditService.save("Save", "API", "Completed", "Employee inserted audit before");
        return employeeRepository.save(employee);
    }


    public EmployeeDTO getEmployee(Long id) {
        return employeeRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    private EmployeeDTO mapToDTO(Employee emp) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(emp.getId());
        dto.setName(emp.getName());
        dto.setSalary(emp.getSalary());
        dto.setDepartmentId(emp.getDepartment().getId());
        dto.setDepartmentName(emp.getDepartment().getName());
        return dto;
    }
}