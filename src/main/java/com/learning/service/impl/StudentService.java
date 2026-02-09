package com.learning.service.impl;


import com.learning.entity.ManyToMany.Course;
import com.learning.entity.ManyToMany.Student;
import com.learning.repository.impl.CourseRepository;
import com.learning.repository.impl.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public StudentService(StudentRepository studentRepo, CourseRepository courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    public Student createStudent(Student student) {
        return studentRepo.save(student);
    }

    public Student enrollStudent(Long studentId, List<Long> courseIds) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<Course> courses = courseRepo.findAllById(courseIds);
        student.getCourses().addAll(courses);

        return student;
    }
}