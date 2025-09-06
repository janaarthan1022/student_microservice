package com.example.student_microservice.service.dto;

public class AddressDto {

	private Integer id;
	private Integer door;
	private String street;
	private String city;

	public AddressDto() {
	}

	public AddressDto(Integer id, Integer door, String street, String city) {
		this.id = id;
		this.door = door;
		this.street = street;
		this.city = city;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getDoor() {
		return door;
	}

	public void setDoor(Integer door) {
		this.door = door;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}
}
