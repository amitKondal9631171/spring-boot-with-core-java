package com.learning.controller.relations;


import com.learning.entity.ManyToMany.Student;
import com.learning.service.impl.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")

public class ManyToManyStudentController {


    private final StudentService studentService;

    public ManyToManyStudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @PostMapping("/{id}/enroll")
    public Student enroll(
            @PathVariable Long id,
            @RequestBody List<Long> courseIds) {
        return studentService.enrollStudent(id, courseIds);
    }


}
