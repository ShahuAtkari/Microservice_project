package com.address_management.Exception;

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

	public String getMessage() {
		return message;
	}

	public HttpStatus getStatus() {
		return status;
	}

}