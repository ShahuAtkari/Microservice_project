package com.apigateway.filter;

import java.nio.charset.StandardCharsets;
import java.security.Key;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class jwtutil {
	
	public static final String SECET_KEY="MNBVCHGFDWERTYUI34567DFGH76543243XCVBGHFD2349872DVFBG9782DFCV";
	
	private Key getKey()
	{
		byte[] val=SECET_KEY.getBytes(StandardCharsets.UTF_8);
		
		return Keys.hmacShaKeyFor(val);
		
	}
	
	public void validateToken(String token)
	{
		Jwts.parser().verifyWith((SecretKey)getKey())
		.build().parseSignedClaims(token);
	}

}
