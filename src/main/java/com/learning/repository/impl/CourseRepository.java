package com.learning.repository.impl;

import com.learning.entity.ManyToMany.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {}