package com.address_management.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.address_management.addressdto.AddressRequest;
import com.address_management.addressdto.AddressResponse;
import com.address_management.addressdto.StudentDTO;
import com.address_management.entity.Address;

public interface AddressService {
	
	public AddressResponse SaveAddress(AddressRequest addressrequest);
	
	public AddressResponse UpdateAddress(Long addressid ,AddressRequest addressrequest);
	
	public AddressResponse GetSingleAddress(Long addressid);
	
	public String DeleteAddress(Long addressId);
	
	public List<Address> AddressList();
	
	public StudentDTO getStudentandAddress(Long id,Long studid);

}
