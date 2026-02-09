package com.learning.repository.impl;

import com.learning.entity.Student;
import com.learning.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;

@Repository
@Scope("prototype")
public class StudentRepositoryImpl implements StudentRepository {

    @Autowired
    private EntityManager entityManager;

    @Override
    public boolean isDbUp() {
        return entityManager.isOpen();
    }



    @Override
    public boolean addStudent(Student student) {
        entityManager.persist(student);
        return true;
    }


}

