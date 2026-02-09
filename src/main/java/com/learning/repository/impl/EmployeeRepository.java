package com.learning.repository.impl;

import com.learning.entity.ManyToOne.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
