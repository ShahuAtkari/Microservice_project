package com.address_management.client;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.address_management.addressdto.StudentDTO;


@FeignClient(name="STUDENT-MANAGEMENT" ,url="${student.service.url}")

public interface StudentClient {
	
	@GetMapping("/get/{id}")
	public StudentDTO getStudent(@PathVariable Long id);
	

}
