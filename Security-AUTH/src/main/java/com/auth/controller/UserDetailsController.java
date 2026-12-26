package com.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth.Exception.BadRequestException;
import com.auth.Exception.ErrorResponse;
import com.auth.entity.UserDetails;
import com.auth.service.UserDetailsService;
import com.auth.userdto.JwtTokenResponse;
import com.auth.userdto.LoginRequest;
import com.auth.userdto.userDetailsdto;

@RestController
@RequestMapping("/auth")
public class UserDetailsController {

	private UserDetailsService userdetails;
	
	private AuthenticationManager authenticationmanager;
	
	public UserDetailsController( UserDetailsService userdetails, AuthenticationManager authenticationmanager)
	{
		this.userdetails=userdetails;
		this.authenticationmanager=authenticationmanager;
	}
	
	@PostMapping("/register")
	public ResponseEntity<userDetailsdto> saveData(@RequestBody UserDetails us)
	{
		
		userDetailsdto savestudent=userdetails.saveUserdetails(us);
		return new ResponseEntity<userDetailsdto> (savestudent,HttpStatus.CREATED);
	}
	
	@PostMapping("/generatetoken")
	public JwtTokenResponse GenerateJwtToken(@RequestBody LoginRequest login)
	{
		try {
			Authentication authentication=authenticationmanager.authenticate(new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword()));

			if(authentication.isAuthenticated())
			{
				return userdetails.GenerateToken(login.getUsername());
				
			}
			else
			{
				  throw new BadRequestException("Invalid request ");
			}
		}
			catch (Exception e) {
				 throw new BadRequestException("Invalid request ");
			}
		
		
	}
}
