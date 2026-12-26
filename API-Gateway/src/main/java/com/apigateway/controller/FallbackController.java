package com.apigateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
public class FallbackController {

	@GetMapping("/studentServiceFallback")
	public Mono<String> studentServiceFallbackmethod()
	{
		return Mono.just("Student Service is down please try again later");
	}
	
	@GetMapping("/addressServiceFallback")
	public Mono<String> addressServiceFallbackmethod()
	{
		return Mono.just("Address Service is down please try again later");
	}
}
