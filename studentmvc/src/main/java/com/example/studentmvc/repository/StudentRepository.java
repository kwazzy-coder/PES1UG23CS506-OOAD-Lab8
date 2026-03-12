package com.example.studentmvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.studentmvc.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);

}