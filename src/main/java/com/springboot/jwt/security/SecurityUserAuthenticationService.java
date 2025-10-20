package com.springboot.jwt.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.springboot.jwt.model.User;
import com.springboot.jwt.repository.UserRepository;

@Component
public class SecurityUserAuthenticationService implements UserDetailsService{

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		// Load data from database for a specific user
		
		System.out.println("SecurityUserAuthenticationService : Load data from database for a specific user"+email);
		
		Optional<User> userInfo = userRepository.findByEmail(email);
		
		if(userInfo.isPresent()) {
			System.out.println("Email Id found in database : "+email);
			return userInfo.get();
		}else {
			System.out.println("Email Id not found in database : "+email);
			throw new UsernameNotFoundException("Email id not found in database : "+email);
		}
		
	}
	
}
