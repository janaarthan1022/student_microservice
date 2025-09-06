package com.example.student_microservice.service.dto;

import java.util.List;

public class UpdateStudentDto {
	private String studentName;
	private List<AddressDto> addresses;

	public UpdateStudentDto() {
	}

	public UpdateStudentDto(String studentName, List<AddressDto> addresses) {
		this.studentName = studentName;
		this.addresses = addresses;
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
