package com.apigateway.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Component;


import com.apigateway.Exception.BadRequestException;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;

@Component
public class AuthFilter extends AbstractGatewayFilterFactory<AuthFilter.Config>{
	
	@Autowired
	private Validator validator;
	
	@Autowired
	jwtutil jwtutils;
	
	public AuthFilter()
	{
		super(Config.class);
	}
	
	public static class Config
	{
		
	}

	@Override
	public GatewayFilter apply(Config config) {

	    return (exchange, chain) -> {

	        // Check whether authentication is required
	        if (validator.predicate.test(exchange.getRequest())) {

	            // Get Authorization header
	            String authHeader = exchange.getRequest()
	                    .getHeaders()
	                    .getFirst(HttpHeaders.AUTHORIZATION);

	            // Check missing Authorization header
	            if (authHeader == null || authHeader.isEmpty()) {
	                throw new BadRequestException("Authorization Header is missing");
	            }

	            // Check Bearer token
	            if (!authHeader.startsWith("Bearer ")) {
	                throw new BadRequestException("Invalid Authorization Header");
	            }

	            // Extract JWT token
	            String token = authHeader.substring(7);

	            try {
	                // Validate JWT token
	                jwtutils.validateToken(token);

	            } catch (Exception e) {
	                throw new BadRequestException("Invalid Token: " + HttpStatus.UNAUTHORIZED);
	            }
	        }

	        // Forward request to microservice
	        return chain.filter(exchange);
	    };
	}
}
