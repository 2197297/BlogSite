package com.blog.user.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils {

	private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
	private final  long expirationMs = 3600000;
	
	public String generateToken(String userName ) {
		return Jwts.builder()
				.setSubject(userName)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + expirationMs))
				.signWith(key)
				.compact();		
	}
	
	public String getUserNameFromToken(String token) {
		 Claims claims = Jwts.parserBuilder()
				 .setSigningKey(key)
				 .build()
				 .parseClaimsJws(token)
				 .getBody();
		 return claims.getSubject();
	}
	
	public boolean validateToken(String token) {
		
		try {
			Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
			return true;
		} catch (Exception e) {
			return false;
		}
		
	}
	
}