package com.example.student_microservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.student_microservice.repo.CourseRepo;
import com.example.student_microservice.service.domain.Course;
import com.example.student_microservice.service.dto.CourseDto;
import com.example.student_microservice.service.mapper.CourseMapper;

@Service
public class CourseService {

	private final CourseRepo repo;

    public CourseService(CourseRepo repo) {
        this.repo = repo;
    }

    public List<CourseDto> listAllCourses() {
        return repo.findAll().stream()
                .map(CourseMapper::toDto)
                .collect(Collectors.toList());
    }

    public CourseDto retrieveCourse(Long id) {
        Course course = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course with id " + id + " not found!"));
        return CourseMapper.toDto(course);
    }
}
