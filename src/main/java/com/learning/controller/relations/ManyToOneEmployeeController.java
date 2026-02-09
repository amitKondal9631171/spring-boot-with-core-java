package com.learning.controller.relations;


import com.learning.entity.ManyToOne.Employee;
import com.learning.entity.ManyToOne.EmployeeDTO;
import com.learning.service.impl.EmployeeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class ManyToOneEmployeeController {

    private final EmployeeService employeeService;

    public ManyToOneEmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Create employee under a department
    @PostMapping("/department/{departmentId}")
    public Employee createEmployee(
            @PathVariable Long departmentId,
            @RequestBody Employee employee) {

        return employeeService.createEmployee(employee, departmentId);
    }

    @GetMapping("/{id}")
    public EmployeeDTO getEmployee(@PathVariable Long id) {
        return employeeService.getEmployee(id);
    }


}
