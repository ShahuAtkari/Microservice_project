package com.school.student_management.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class StudentResponse {
	
	  private Long id; 
	 
	  private String firstName;
	  
	  private String lastName;
	  
	  private String email;
	  
	  private String phone;
	  
	  private LocalDate dateofBirth;
	  
	  private String gender;
	  
	  private String addmissionNumber;
	  
	  private Integer departmentId;

}
