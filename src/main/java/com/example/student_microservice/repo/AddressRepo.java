package com.example.student_microservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.student_microservice.service.domain.Address;

public interface AddressRepo extends JpaRepository<Address, Integer>{

}
