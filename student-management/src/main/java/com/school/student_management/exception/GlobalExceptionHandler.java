package com.school.student_management.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException res)
	{
		ErrorResponse errorresponse=new ErrorResponse(res.getMessage(), res.getStatus());
		return new ResponseEntity<>(errorresponse,res.getStatus());
	}
	
	
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException bad)
	{
		ErrorResponse er=new ErrorResponse(bad.getMessage(),bad.getStatus());
		return new ResponseEntity<ErrorResponse>(er,bad.getStatus());
	}
	
	

}
