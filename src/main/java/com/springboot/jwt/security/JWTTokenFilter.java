package com.springboot.jwt.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTTokenFilter extends OncePerRequestFilter{

	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private SecurityUserAuthenticationService securityUserAuthenticationService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		// 1. Token Available or not
		// Header : Authorization : Token Value
		
		String jwtToken = request.getHeader("Authorization");
		
		String username = null;
		
		if(jwtToken != null && !jwtToken.isBlank() && !jwtToken.isEmpty()) {
			
			System.out.println("OncePerRequestFilter : Token presented, Incoming Token :"+jwtToken);
			
			// validate the token :
			// is username from token matching to requested username
			
			// Getting username from token
			
			username = jwtUtil.getUserIdFromToken(jwtToken);
			
			System.out.println("Request came from an user : "+username);
			
		}else {
			System.out.println("OncePerRequestFilter : Token not presented, Please add a token.");
		}
		
		// Token username is matching to request username or not 
		
		if(username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			
			System.out.println("OncePerRequestFilter : Get user info from the database by passing user id : got from the token");
			
			// Get user info from the database by passing user id : got from the token
			// why?
			
			// valid token but account got deleted before making new request.
			// dynamically calling user info from the database.
			
			UserDetails userDetails = securityUserAuthenticationService.loadUserByUsername(username);
			
			// Now passing username (came from DB) to token validator
			System.out.println("OncePerRequestFilter : Now validating token is expired or not & matching username also");
			
			Boolean isValidToken = jwtUtil.isValidToken(jwtToken, userDetails.getUsername());
			
			System.out.println("OncePerRequestFilter : Token Validation Result :"+isValidToken);
			
			if(isValidToken) {
				
				System.out.println("OncePerRequestFilter : Setting security context for that username.");
				
				UsernamePasswordAuthenticationToken authenticationToken =
						new UsernamePasswordAuthenticationToken(userDetails, null);
				
				authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				
				SecurityContextHolder.getContext().setAuthentication(authenticationToken);
			}else {
				System.out.println("Token is Invalid, Please try with valid token!");
			}
			
		}
		
		filterChain.doFilter(request, response);
	}
	
}
