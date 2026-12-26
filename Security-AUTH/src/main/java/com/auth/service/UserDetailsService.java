package com.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth.Exception.BadRequestException;
import com.auth.entity.UserDetails;
import com.auth.repository.UserDetailsRepository;
import com.auth.userdto.JwtTokenResponse;
import com.auth.userdto.userDetailsdto;
import com.auth.util.JwtUtil;

@Service
public class UserDetailsService {

	private final  UserDetailsRepository userrepository;
	
	private final PasswordEncoder passwordencoder;
	
	private final JwtUtil jwtutil;
	
	public UserDetailsService( UserDetailsRepository userrepository,PasswordEncoder passwordencoder,JwtUtil jwtutil)
	{
		this.userrepository=userrepository;
		this.passwordencoder=passwordencoder;
		this.jwtutil=jwtutil;
	}
	
	public userDetailsdto saveUserdetails(UserDetails userdetail)
	{
		
			boolean ispresent=userrepository.existsByUsername(userdetail.getUsername());
		if(ispresent==false)
		{
		userdetail.setPassword(passwordencoder.encode(userdetail.getPassword()));
		UserDetails userdetailsdto =userrepository.save(userdetail);
		
		return new userDetailsdto(
				userdetailsdto.getId(),
				userdetailsdto.getUsername(),
				userdetailsdto.getEmail(),
				userdetailsdto.getRole());
		}
		else
		{
			throw new BadRequestException("User already Exist");
		}
		
	}
	
	public JwtTokenResponse GenerateToken(String username)
	{
		String token=jwtutil.GenerateJwtToken(username);
		JwtTokenResponse response=new JwtTokenResponse();
		response.setToken(token);
		response.setType("Bearer");
		response.setValiduntil(jwtutil.ExtractExpiration(token).toString());
		
		return response;
		
	}
	
}
