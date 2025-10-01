package com.redies.chche.service.Impl;

import com.redies.chche.entity.Student;
import com.redies.chche.repository.StudentRepository;
import com.redies.chche.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepository repository;

    @Override
    @CacheEvict(value = "studentsCacheList", allEntries = true)
    public Student addStudent(Student student) {
        return repository.save(student);
    }

    @Override
    @Cacheable(value = "studentsCacheList")
    public List<Student> getAll() {
        return repository.findAll();
    }

    @Override
    @CacheEvict(value = "studentsCacheList", allEntries = true)
    @CachePut(value = "studentCache", key = "#id")
    public Student updateStudent(Student student, Long id) {
        Optional<Student> byId = repository.findById(id);
        if(byId.isPresent()){
            Student student1 = byId.get();
            student1.setStudentName(student.getStudentName());
            return repository.save(student1);
        }
        else{
            throw new RuntimeException("not found");
        }

    }

    @Override
    @Cacheable(value = "studentCache", key = "#id")
    public Student getById(Long id) {
        Optional<Student> byId = repository.findById(id);
        if(byId.isPresent()){
            return byId.get();
        }else{
            throw new RuntimeException("not found");
        }
    }

    @Override
    @CacheEvict(value = {"studentCache", "studentsCacheList"}, key = "#id", allEntries = true)
    public void deleteById(Long id) {
        Optional<Student> byId = repository.findById(id);
        if(byId.isPresent()){
            repository.deleteById(id);
        }else{
            throw new RuntimeException("not found");
        }
    }
}
