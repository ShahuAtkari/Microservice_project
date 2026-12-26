package com.auth.config;

import java.beans.Customizer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.auth.service.MyUserDetailService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	//it encode the password 
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	//this filterchain method filters the urls according to the permission
	//inside the request matchers url are permited to all user to user.
	@Bean
	public SecurityFilterChain urlfilterchain(HttpSecurity httpurl) throws Exception
	{
		httpurl.csrf(c->c.disable()).authorizeHttpRequests(req->{
		
				req
                .requestMatchers( "/","/eureka/**","/actuator/**"
                    ).permitAll().requestMatchers("/auth/register","/auth/generatetoken").permitAll();
				req.anyRequest().permitAll();
		
		}).userDetailsService(userdetail())
		.httpBasic(org.springframework.security.config.Customizer.withDefaults());
		
		return httpurl.build();
	}
	
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)
	{
		return configuration.getAuthenticationManager();
	}
	
	public UserDetailsService userdetail()
	{
		return new MyUserDetailService();
	}
}
