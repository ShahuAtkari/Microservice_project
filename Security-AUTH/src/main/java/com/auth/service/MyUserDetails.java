package com.auth.service;

import java.util.Arrays;
import java.util.Collection;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.auth.userdto.userDetailsdto;

public class MyUserDetails implements UserDetails{
	
	
	com.auth.entity.UserDetails uDetails;
	
	public MyUserDetails(com.auth.entity.UserDetails userdata) {
	
		this.uDetails=userdata;
		
	}
	

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
	
		return Arrays.stream(uDetails.getRole().split(",")).map(SimpleGrantedAuthority::new).toList();
	}

	@Override
	public @Nullable String getPassword() {
		// TODO Auto-generated method stub
		return uDetails.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return uDetails.getUsername();
	}

}
