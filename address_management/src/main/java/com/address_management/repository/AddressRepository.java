package com.address_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.address_management.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{
	
	

}
