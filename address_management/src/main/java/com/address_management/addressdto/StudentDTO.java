package com.address_management.addressdto;

import java.time.LocalDate;

import com.address_management.entity.Address;

import lombok.Data;
@Data
public class StudentDTO {
	
	 private Long id; 
		
	  private String firstName;
	  
	  private String lastName;
	  
	  private String email;
	  
	  private String phone;
	  
	  private LocalDate dateofBirth;
	  
	  private String gender;
	  
	  private String addmissionNumber;
	  
	  private Integer departmentId;
	   
	  private Address address;

}
