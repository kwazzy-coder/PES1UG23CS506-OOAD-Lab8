package com.example.studentmvc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmvc.model.Student;
import com.example.studentmvc.repository.StudentRepository;
import com.example.studentmvc.exception.DuplicateEmailException;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student saveStudent(Student student){

        if(repository.existsByEmail(student.getEmail())){
            throw new DuplicateEmailException("Email already exists. Please use a different email.");
        }

        return repository.save(student);
    }

    public List<Student> getAllStudents(){
        return repository.findAll();
    }
}