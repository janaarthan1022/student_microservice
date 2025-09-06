package com.example.student_microservice.service.dto;

import java.util.List;

public class CourseDto {
    private Long id;
    private String courseName;
    private List<StudentDtoLight> students;

    public CourseDto() {}

    public CourseDto(Long id, String courseName, List<StudentDtoLight> students) {
        this.id = id;
        this.courseName = courseName;
        this.students = students;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public List<StudentDtoLight> getStudents() {
        return students;
    }

    public void setStudents(List<StudentDtoLight> students) {
        this.students = students;
    }
}
