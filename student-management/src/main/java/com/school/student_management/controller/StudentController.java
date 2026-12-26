package com.school.student_management.controller;


import java.util.Optional;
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
import com.school.student_management.dto.StudentRequest;
import com.school.student_management.dto.StudentResponse;
import com.school.student_management.service.StudentService;


@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	//creating the student data
	@PostMapping("create")
	public ResponseEntity<StudentResponse> saveStudent(@RequestBody StudentRequest studentdto)
	{
		StudentResponse createStudent = studentService.SaveStudent(studentdto);
		return new ResponseEntity<>(createStudent,HttpStatus.OK);
	}
	
	//getting the student data by id
	@GetMapping("/get/{id}")
	public Optional<StudentResponse> getStudent(@PathVariable Long id)
	{
		return Optional.of(studentService.getStudent(id));
	}

	//updating the data of the student by id
	@PutMapping("/update/{id}")
	public StudentResponse updateStudent(@PathVariable Long id,@RequestBody StudentRequest studentdata)
	{
		StudentResponse updaterespose=studentService.UpdateStudent(id,studentdata);
		
		return updaterespose;
	}
	
	//delete the data of the student from the table
	@DeleteMapping("/delete/{id}")
	public String deleteStudent(@PathVariable Long id)
	{
		String data=studentService.DeleteStudent(id);
		return data;
	}
	
	//list down the data of the students
	@GetMapping("/list")
	public  ResponseEntity<Iterable<StudentResponse>> ListofStudents()
	{
		Iterable<StudentResponse> sf= studentService.ListStudent();
		return new ResponseEntity<>(sf,HttpStatus.OK);
	
	}
	
	
	
}
