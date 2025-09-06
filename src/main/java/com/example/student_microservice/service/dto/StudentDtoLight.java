package com.example.student_microservice.service.dto;

public class StudentDtoLight {
    private Long id;
    private String studentName;

    public StudentDtoLight() {}

    public StudentDtoLight(Long id, String studentName) {
        this.id = id;
        this.studentName = studentName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
}
