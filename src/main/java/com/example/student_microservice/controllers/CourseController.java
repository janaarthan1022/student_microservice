package com.example.student_microservice.controllers;


import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_microservice.service.CourseService;
import com.example.student_microservice.service.dto.CourseDto;

@RestController
public class CourseController {

	private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping("/courses")
    public List<CourseDto> listAllCourses() {
        return service.listAllCourses();
    }

    @GetMapping("/courses/{id}")
    public CourseDto retrieveCourse(@PathVariable Long id) {
        return service.retrieveCourse(id);
    }
}
