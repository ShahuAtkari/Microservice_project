package com.address_management.Exception;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class CustomException extends RuntimeException{
	
	private HttpStatus status;
	
	public CustomException(String message,HttpStatus status)
	{
		super(message);
		this.status=status;
		
	}
	public CustomException(String message)
	{
		super(message);
		this.status=HttpStatus.INTERNAL_SERVER_ERROR;
	}
	

}
