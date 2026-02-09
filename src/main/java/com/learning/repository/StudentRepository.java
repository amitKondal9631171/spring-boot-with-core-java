package com.learning.repository;

import com.learning.entity.Student;

public interface StudentRepository {
    boolean isDbUp();

    boolean addStudent(Student student);
    // boolean addStudentInBulk(List<Student> student);
}
