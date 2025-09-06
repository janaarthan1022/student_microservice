package com.example.student_microservice.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_microservice.service.StudentService;
import com.example.student_microservice.service.domain.Student;
import com.example.student_microservice.service.dto.StudentDto;
import com.example.student_microservice.service.dto.UpdateStudentDto;

@RestController
public class StudentController {

	private StudentService service;

	public StudentController(StudentService service) {
		super();
		this.service = service;
	}

	@GetMapping("/students")
	public List<Student> listAllStudents() {
		return service.listAllStudents();
	}
	
	@GetMapping("/students/{id}")
	public StudentDto retrieveStudent(@PathVariable Long id) {
		return service.retrieveStudent(id);
	}
	
	@PatchMapping("/students/{id}")
	public StudentDto updatedStudent(@PathVariable Long id, @RequestBody UpdateStudentDto student) {
		return service.patchStudent(id, student);
		
	}

}
