package com.school.student_management.serviceImpl;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;
import javax.swing.text.html.parser.Entity;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.school.student_management.dto.StudentRequest;
import com.school.student_management.dto.StudentResponse;
import com.school.student_management.entity.Student;
import com.school.student_management.exception.BadRequestException;
import com.school.student_management.exception.ResourceNotFoundException;
import com.school.student_management.repository.StudentRepository;
import com.school.student_management.service.StudentService;


@Service
public class StudentServiceImpl implements StudentService {
	
	private final StudentRepository studentrepository;
	private final ModelMapper mapper;
	
	public StudentServiceImpl(StudentRepository studentrepository,ModelMapper mapper)
	{
		this.studentrepository=studentrepository;
		this.mapper=mapper;
	}
	
	@Override
	public StudentResponse SaveStudent(StudentRequest studentdto) {
	
		if(studentdto.getId()!=null )
		{
			throw new BadRequestException("already exists with id "+studentdto.getId());
		}
		if(studentrepository.existsByEmail(studentdto.getEmail()))
		{
			throw new BadRequestException("Student Already exist");
		}
		
		Student mapstudent=mapper.map(studentdto, Student.class);
		Student savestudent=studentrepository.save(mapstudent);
		return mapper.map(savestudent, StudentResponse.class);
	
	}

	
	
	@Override
	public StudentResponse UpdateStudent(Long studentid, StudentRequest studentdto) {
		
		if(studentid==null || studentdto.getId()==null)
		{
			throw new BadRequestException("Please provide the Student id");
		}
		
		if(!studentid.equals(studentdto.getId()))
		{
			throw new BadRequestException("Student id missmatch "+studentid +" and "+studentdto.getId());
		}
		
		studentrepository.findById(studentid).orElseThrow(()->new ResourceNotFoundException("Student is not present with id "+studentid));
		Student stdentity=mapper.map(studentdto, Student.class);
		Student std=studentrepository.save(stdentity);
		
		return mapper.map(std, StudentResponse.class);
	}
	
	

	@Override
	public String DeleteStudent(Long studentid) {
		studentrepository.findById(studentid).orElseThrow(()-> new ResourceNotFoundException("Student not found with id "+studentid));
		studentrepository.deleteById(studentid);
		return "Student Deleted Successfully.......";
	}

	
	
	@Override
	public StudentResponse getStudent(Long studentid) throws ResourceNotFoundException {
		Student getstd=studentrepository.findById(studentid).orElseThrow(()->new ResourceNotFoundException("Student not found with id "+studentid));
		StudentResponse strd=mapper.map(getstd, StudentResponse.class);
		return strd;
	}

	
	
	@Override
	public List<StudentResponse> ListStudent() {

		List<Student> studentlist=studentrepository.findAll();
		if(studentlist.isEmpty())
		{
			throw new ResourceNotFoundException("Students not Found...!");
		}
		return studentlist.stream().map(stud->mapper.map(stud, StudentResponse.class)).toList() ;
	}
	
	
		
	}
	
	

	
	
	


