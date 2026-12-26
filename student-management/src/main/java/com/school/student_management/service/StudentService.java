package com.school.student_management.service;

import java.util.List;
import java.util.Optional;

import com.school.student_management.dto.StudentRequest;
import com.school.student_management.dto.StudentResponse;
import com.school.student_management.entity.Student;


public interface StudentService {
	
	
	public StudentResponse SaveStudent(StudentRequest studentdto);
	
	public StudentResponse UpdateStudent(Long studentid,StudentRequest studentdto);
	
	public String DeleteStudent(Long studentid);
	
	public StudentResponse getStudent(Long studentid);
	
	public List<StudentResponse> ListStudent();

}
