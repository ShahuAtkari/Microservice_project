package com.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.auth.repository.UserDetailsRepository;
@Service
public class MyUserDetailService implements UserDetailsService{
	@Autowired
	private UserDetailsRepository userrepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		com.auth.entity.UserDetails us=userrepo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User Not Found"));
		return new MyUserDetails(us);
	}

}
