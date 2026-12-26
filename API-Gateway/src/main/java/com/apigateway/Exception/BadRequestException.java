package com.apigateway.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class BadRequestException extends RuntimeException{

	private String message;
	private HttpStatus status;
	
	public BadRequestException(String message)
	{
		//super(message);
		this.message=message;
		this.status=HttpStatus.BAD_REQUEST;
	}

	public BadRequestException(String message,HttpStatus stauts)
	{
		//super(message);
		this.message=message;
		this.status=status;
	}

	public String getMessage() {
		return message;
	}

	public HttpStatus getStatus() {
		return status;
	}

}