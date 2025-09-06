package com.example.student_microservice.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.student_microservice.repo.StudentRepo;
import com.example.student_microservice.service.domain.Address;
import com.example.student_microservice.service.domain.Student;
import com.example.student_microservice.service.dto.StudentDto;
import com.example.student_microservice.service.dto.UpdateStudentDto;
import com.example.student_microservice.service.mapper.StudentMapper;

@Service
public class StudentService {

	private StudentRepo repo;

	public StudentService(StudentRepo repo) {
		super();
		this.repo = repo;
	}

	public List<Student> listAllStudents() {
		return repo.findAll();
	}

	public StudentDto retrieveStudent(Long id) {
		Student entity = repo.findById(id).get();
		StudentDto student = StudentMapper.toDto(entity);
		return student;
	}

	@Transactional
	public StudentDto patchStudent(Long id, UpdateStudentDto dto) {
		Student student = repo.findById(id)
				.orElseThrow(() -> new RuntimeException("Student with id " + id + " is not found !!!"));
		student.getAddresses().size();
		if (dto.getStudentName() != null) {
			student.setStudentName(dto.getStudentName());
		}
		// Wont allow to edit existing address
		/*
		 * if (dto.getAddresses() != null) {
		 * student.setAddresses(dto.getAddresses().stream().map(AddressMapper::toEntity)
		 * .collect(Collectors.toList())); }
		 */
		// Allow to edit only existing address
		if (dto.getAddresses() != null) {
			for (var addressDto : dto.getAddresses()) {
				if (addressDto.getId() != null) {
					Address existing = student.getAddresses().stream().filter(a -> a.getId().equals(addressDto.getId()))
							.findFirst().orElseThrow(
									() -> new RuntimeException("Address not found with id: " + addressDto.getId()));
					if (addressDto.getDoor() != null)
						existing.setDoor(addressDto.getDoor());
					if (addressDto.getStreet() != null)
						existing.setStreet(addressDto.getStreet());
					if (addressDto.getCity() != null)
						existing.setCity(addressDto.getCity());
				} else {
					Address newAddress = new Address();
	                newAddress.setDoor(addressDto.getDoor());
	                newAddress.setStreet(addressDto.getStreet());
	                newAddress.setCity(addressDto.getCity());
	                newAddress.setStudent(student);
	                student.getAddresses().add(newAddress);
				}
			}
		}
		//student.getAddresses().forEach(address -> address.setStudent(student));
		return StudentMapper.toDto(repo.save(student));
	}

}
