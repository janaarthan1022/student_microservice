package com.example.student_microservice.service.mapper;

import java.util.stream.Collectors;

import com.example.student_microservice.service.domain.Student;
import com.example.student_microservice.service.dto.StudentDto;

public class StudentMapper {

	public static Student toEntity(StudentDto dto) {
		if (dto == null) {
			return null;
		}
		Student student = new Student();
		student.setId(dto.getId());
		student.setStudentName(dto.getStudentName());
		if (dto.getAddresses() != null) {
			student.setAddresses(dto.getAddresses().stream().map(AddressMapper::toEntity).collect(Collectors.toList()));
		}

		return student;
	}

	public static StudentDto toDto(Student student) {
		if (student == null) {
			return null;
		}
		return new StudentDto(student.getId(), student.getStudentName(),
				student.getAddresses() != null
						? student.getAddresses().stream().map(AddressMapper::toDto).collect(Collectors.toList())
						: null);
	}
}
