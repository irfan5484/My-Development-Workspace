package com.coders.jwt.jwt;

import java.security.PrivateKey;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {
	
	private String secretKey="mysecretgyufvfgisiufhwuihewrjbjhjhjvhvjhvjhvjhvjhvjhvjhvjhvjjvjhvjvjjhwiuhgwiuir";

	public String generateToken(String username) {
		// TODO Auto-generated method stub
		
		
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
				.signWith(SignatureAlgorithm.HS256, secretKey)
				.compact();
	}

	public String extractUserName(String token) {
		// TODO Auto-generated method stub
		
		return Jwts.parser()
				.setSigningKey(secretKey)
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
				
	}

	public boolean validToken(String token) {
		// TODO Auto-generated method stub
		
		try {
			extractUserName(token);
			System.out.println("valid token ");
			return true;
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("invalid token ");
			return false;
		}
		
	}

}
