package com.example.student_microservice.service.mapper;

import java.util.stream.Collectors;

import com.example.student_microservice.service.domain.Course;
import com.example.student_microservice.service.dto.CourseDto;
import com.example.student_microservice.service.dto.StudentDtoLight;

public class CourseMapper {

    public static CourseDto toDto(Course course) {
        if (course == null) {
            return null;
        }

        return new CourseDto(
            course.getId(),
            course.getCourseName(),
            course.getStudents() != null
                ? course.getStudents().stream()
                    .map(s -> new StudentDtoLight(s.getId(), s.getStudentName()))
                    .collect(Collectors.toList())
                : null
        );
    }
    
}
