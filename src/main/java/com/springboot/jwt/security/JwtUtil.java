package com.springboot.jwt.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private final String SECRET_KEY = "wertyuiopsad345678mnnejru4569o5i7uinmfd4578cwe5678ikmnbgt678olmnbgfinrhjermdhfrtmjtrgjei574";
	
	private final long TOKEN_EXPIRY_DURATION = 5 * 60 * 1000;
	
	// Decoding Secret Key
	
	private SecretKey getSecretKey() {
		byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
		return Keys.hmacShaKeyFor(keyBytes);
	}
	
	// Create a token
	
	public String createToken(String username) {
		
		String token = null;
		
		token = Jwts
				.builder()
				.subject(username)
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + TOKEN_EXPIRY_DURATION))
				.signWith(getSecretKey())
				.compact();
		
		System.out.println("Generated Token : "+token);
		
		return token;
	}
	
	// get user id from token
	
	public String getUserIdFromToken(String token) {
		return Jwts
				.parser()
				.verifyWith(getSecretKey())
				.build()
				.parseSignedClaims(token)
				.getPayload()
				.getSubject();
	}
	
	// check if the token has expired 
	
	public boolean isTokenExpired(String token) {
         Date expiryTime =  Jwts
				.parser()
			    .verifyWith(getSecretKey())
			    .build()
			    .parseSignedClaims(token)
			    .getPayload()
			    .getExpiration();
         
         System.out.println("Token Expiry Time:"+expiryTime);
         return expiryTime.after(new Date());
	}
	
	// Validate the token
	
	public boolean isValidToken(String token, String username) {
		String usernameFromToken = getUserIdFromToken(token);
		System.out.println("User id retrieved from token:"+usernameFromToken);
		return usernameFromToken.equalsIgnoreCase(username) && isTokenExpired(token);
	}
	
}
