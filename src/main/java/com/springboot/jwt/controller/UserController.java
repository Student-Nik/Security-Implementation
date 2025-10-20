package com.springboot.jwt.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.jwt.dto.ChangePassword;
import com.springboot.jwt.dto.LoginRequest;
import com.springboot.jwt.dto.UserDto;
import com.springboot.jwt.security.JwtUtil;
import com.springboot.jwt.service.UserService;

@RestController
public class UserController {

	@Autowired
	private UserService userService;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@PostMapping("/public/user/signup")
	public String signUpUser(@RequestBody UserDto userDto) {
		userService.signUp(userDto);
		return "Registration done!";
	}
	
	@PostMapping("/public/user/signin")
	public ResponseEntity<String> signIn(@RequestBody LoginRequest loginRequest) {
		
		// Validation of Credentials : username and password
		
		String response = null;
		
		UsernamePasswordAuthenticationToken credentials = new
		   UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());
		
		try {
		Authentication auth = authenticationManager.authenticate(credentials);
		//System.out.println(auth.getCredentials().toString());
		}catch(BadCredentialsException ex) {
			System.err.println("UserController : Bad Credentials");
			response = "Invalid Credentials";
			return new ResponseEntity<String>(response, HttpStatusCode.valueOf(401));
		}
		
		String token = jwtUtil.createToken(loginRequest.getUsername());
		
		System.out.println(token);
		
	    HttpHeaders responseHeaders = new HttpHeaders();
	    
	    responseHeaders.add("Authorization", token);
		
	    System.out.println("Token sending via headers");
		return new ResponseEntity<String>("Welcome to Home "+loginRequest.getUsername(),responseHeaders, HttpStatus.valueOf(200));
		// return userService.signIn(loginRequest);
	}
	
	@GetMapping("public/contact/info")
	public String getContactInfo() {
		return "Call: +91 7219213732 Email:nkute611@gmail.com";
	}
	
	@PostMapping("/api/user/change/password/{userId}")
	public String changePassword(@RequestBody ChangePassword changePasswordDto, @PathVariable Long userId) {
		return userService.changePassword(changePasswordDto, userId);
	}
	
	@DeleteMapping("/api/user/delete/{userId}")
	public String deleteProfile(@PathVariable Long userId) {
		return userService.deleteProfile(userId);
	}
	
	@PostMapping("/api/user/upload/reel")
	public String uploadReel() {
		return "Reel Uploaded successfully!";
	}

}
