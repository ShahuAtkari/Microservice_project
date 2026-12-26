package com.apigateway.filter;

import java.util.List;
import java.util.function.Predicate;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

@Component
public class Validator {
	
	AntPathMatcher antpathmatcher=new AntPathMatcher();
	
	public static final List<String> endpoints=List.of("/auth/register","/generatetoken","/validatetoken/{token}");
	
	
	//its checking the upcoming endpoints are true are false if they are true means the endpoints are not comes from the above methion endpoints.
	public Predicate<ServerHttpRequest> predicate= serverhttprequest->{
		String requestpath=serverhttprequest.getURI().getPath();
		
		return endpoints.stream().noneMatch(uri->antpathmatcher.match(uri, requestpath));
	};

}
