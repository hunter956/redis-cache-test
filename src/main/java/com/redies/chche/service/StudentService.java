package com.redies.chche.service;


import com.redies.chche.entity.Student;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface StudentService {
    Student addStudent(Student student);

    List<Student> getAll();

    Student updateStudent(Student student, Long id);

    Student getById(Long id);

    void deleteById(Long id);
}
