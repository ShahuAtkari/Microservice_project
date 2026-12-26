package com.address_management.config;

import java.io.InputStream;

import org.springframework.stereotype.Component;

import com.address_management.Exception.CustomException;
import com.address_management.Exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import feign.Response;
import feign.codec.ErrorDecoder;
@Component
public class CustomErrorDecoder implements ErrorDecoder {
	
	@Override
	public Exception decode(String methodkey,Response response)
	{
		ObjectMapper objmapper=new ObjectMapper();
		objmapper.findAndRegisterModules();
		
		try(InputStream ie=response.body().asInputStream())
		{
			ErrorResponse rs=objmapper.readValue(ie, ErrorResponse.class);
			
			return new CustomException(
                    rs.getMessage(),
                    rs.getStatus());
		}catch(Exception ex)
		{
			return new CustomException("Internal_Server_Error");
		}
	}

}
