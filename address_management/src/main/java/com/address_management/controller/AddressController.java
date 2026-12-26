package com.address_management.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.address_management.addressdto.AddressRequest;
import com.address_management.addressdto.AddressResponse;
import com.address_management.addressdto.StudentDTO;
import com.address_management.service.AddressService;

@RestController
@RequestMapping("/address")
public class AddressController {
	
	@Autowired
	private AddressService addresservice;
	
	@PostMapping("/save")
	ResponseEntity<AddressResponse> SaveAddress(@RequestBody AddressRequest addressrequest)
	{
		AddressResponse addresponse=addresservice.SaveAddress(addressrequest);
		return new ResponseEntity<AddressResponse>(addresponse,HttpStatus.CREATED);
	}
	
	@PutMapping("/update/{addressid}")
	ResponseEntity<AddressResponse> UpdateAddress(@PathVariable Long addressid,@RequestBody AddressRequest addreq)
	{
		AddressResponse addresponse=addresservice.UpdateAddress(addressid, addreq);
		return new ResponseEntity<AddressResponse>(addresponse,HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/delete/{id}")
	String DeleteAddress(@PathVariable Long id)
	{
		return addresservice.DeleteAddress(id);
	}
	
	@GetMapping("/getaddress/{id}")
	ResponseEntity<AddressResponse> GetAddress(@PathVariable Long id)
	{
		AddressResponse addr=addresservice.GetSingleAddress(id);
		return new ResponseEntity<AddressResponse>(addr,HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/{addressid}/student/{studid}")
	ResponseEntity<StudentDTO> GetStudentAddressDetails(@PathVariable Long addressid,@PathVariable Long studid)
	{
		StudentDTO did=addresservice.getStudentandAddress(addressid,studid);
		return new ResponseEntity<StudentDTO>(did,HttpStatus.ACCEPTED);
	}

}
