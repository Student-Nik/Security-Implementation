package com.springboot.jwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.jwt.security.JwtUtil;

@RestController
public class JwtTestController {

	@Autowired
	private JwtUtil jwtUtil;
	
	@GetMapping("/jwt/create/token/{username}")
	public String getToken(@PathVariable String username) {
		return jwtUtil.createToken(username);
	}
	
	@GetMapping("/jwt/validate/token")
	public Boolean validateToken() {
		return jwtUtil.isValidToken("eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJua3V0ZTYxMUBnbWFpbC5jb20iLCJpYXQiOjE3NTM3MTI4MDcsImV4cCI6MTc1MzcxMzEwN30.mgCqgA6I1EY0tStYboQ3mmD7KEqbnyStEOKMrpRfl9cFhllh3pEpN8M_0HnHG3gUaeVG4TeDZEFcvvP8ZuAuYQ", "nkute61@gmail.com");
	}
}
