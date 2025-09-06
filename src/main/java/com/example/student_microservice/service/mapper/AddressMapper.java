package com.example.student_microservice.service.mapper;

import com.example.student_microservice.service.domain.Address;
import com.example.student_microservice.service.dto.AddressDto;

public class AddressMapper {

	public static Address toEntity(AddressDto dto) {
		if (dto == null) {
			return null;
		}
		return new Address(dto.getId(), dto.getDoor(), dto.getStreet(), dto.getCity());
	}

	public static AddressDto toDto(Address entity) {
		if (entity == null) {
			return null;
		}
		return new AddressDto(entity.getId(), entity.getDoor(), entity.getStreet(), entity.getCity());
	}
}
