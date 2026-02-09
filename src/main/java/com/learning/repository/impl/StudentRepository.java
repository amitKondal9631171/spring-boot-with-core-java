package com.learning.repository.impl;

import com.learning.entity.ManyToMany.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {}
