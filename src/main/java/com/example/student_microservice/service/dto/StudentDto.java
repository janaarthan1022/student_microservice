package com.example.student_microservice.service.dto;

import java.util.List;

public class StudentDto {

	private Long id;
	private String studentName;
	private List<AddressDto> addresses;

	public StudentDto() {
	}

	public StudentDto(Long id, String studentName, List<AddressDto> addresses) {
		this.id = id;
		this.studentName = studentName;
		this.addresses = addresses;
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

	public List<AddressDto> getAddresses() {
		return addresses;
	}

	public void setAddresses(List<AddressDto> addresses) {
		this.addresses = addresses;
	}


}
