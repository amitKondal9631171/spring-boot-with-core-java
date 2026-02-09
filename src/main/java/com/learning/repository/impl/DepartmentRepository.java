package com.learning.repository.impl;

import com.learning.entity.ManyToOne.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
