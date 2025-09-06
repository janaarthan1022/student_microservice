package com.example.student_microservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.student_microservice.service.domain.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {

}
