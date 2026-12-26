package com.address_management.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration.AccessLevel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import feign.codec.ErrorDecoder;
@Configuration
public class AppConfig {
	
	@Bean
	public ModelMapper AddressMapper() {
		
		ModelMapper addmaper=new ModelMapper();
		
		 addmaper.getConfiguration().setFieldAccessLevel(AccessLevel.PRIVATE).setFieldMatchingEnabled(true);
		
		 return addmaper;
		
	}
	


}
