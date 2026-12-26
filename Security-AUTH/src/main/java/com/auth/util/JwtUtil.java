package com.auth.util;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	public static final String SECET_KEY="MNBVCHGFDWERTYUI34567DFGH76543243XCVBGHFD2349872DVFBG9782DFCV";
	
	public String GenerateJwtToken(String username)
	{
		Map<String, Object> claims=new HashMap<>();
		claims.put("emails", "pranay@gmail.com");
		
		return Jwts.builder().subject(username)
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis()+1000*60*20))
				.claims(claims).signWith(getKey()).compact();
	}
	
	private Key getKey()
	{
		byte[] val=SECET_KEY.getBytes(StandardCharsets.UTF_8);
		
		return Keys.hmacShaKeyFor(val);
		
	}
	
	private Claims getClaims(String token)
	{
		return Jwts.parser().
				verifyWith((SecretKey)getKey())
				.build().parseSignedClaims(token)
				.getPayload();
	}

	public Date ExtractExpiration(String token)
	{
		return getClaims(token).getExpiration();
	}
}
