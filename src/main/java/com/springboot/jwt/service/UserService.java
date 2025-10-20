package com.springboot.jwt.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.springboot.jwt.dto.ChangePassword;
import com.springboot.jwt.dto.LoginRequest;
import com.springboot.jwt.dto.UserDto;
import com.springboot.jwt.model.User;
import com.springboot.jwt.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder ;
	
	public void signUp(UserDto userDto) {
		User user = new User();
		user.setFirstName(userDto.getFirstName());
		user.setLastName(userDto.getLastName());
		user.setEmail(userDto.getEmail());
		user.setPassword(bCryptPasswordEncoder.encode(userDto.getPassword())); // encoding
		
		userRepository.save(user);
	}
	
	public String signIn(@RequestBody LoginRequest request) {
		  Optional<User> user = userRepository.findByEmailAndPassword(request.getUsername(),request.getPassword());
		  if(user.isPresent()) {
			  return "Login Successful!";
		  }else {
			  return "Invalid Email or Password!";
		  }
	}
	
	public String changePassword(ChangePassword changePasswordDto, Long userId) {
		Optional<User> userInfo = userRepository.findById(userId);
		
		if(userInfo.isPresent()) {
			User user = userInfo.get();
			user.setPassword(bCryptPasswordEncoder.encode(changePasswordDto.getNewPassword()));
			
			userRepository.save(user);
			
			return "Password changed successfully!";
		}else {
			return "User not found,"+userId;
			
		}
	}

	public String deleteProfile(Long userId) {
		
		Optional<User> info = userRepository.findById(userId);
		
		if(info.isPresent()) {
			userRepository.deleteById(userId);
			return "User deleted Successfully";
		}else {
			return "User not found,"+userId;
		}	
	}
	
	
}
