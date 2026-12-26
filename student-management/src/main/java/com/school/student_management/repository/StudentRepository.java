package com.school.student_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.school.student_management.dto.StudentRequest;
import com.school.student_management.dto.StudentResponse;
import com.school.student_management.entity.Student;

public interface StudentRepository  extends JpaRepository<Student, Long>

{
   public boolean existsByEmail(String string);
}
