package com.auth.Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.auth.Exception.*;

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
	
	@ExceptionHandler(CustomException.class)
	public ResponseEntity<ErrorResponse> handleCustomException(CustomException res)
	{
		ErrorResponse errorresponse=new ErrorResponse(res.getMessage(), res.getStatus());
		return new ResponseEntity<>(errorresponse,res.getStatus());
	}

}
