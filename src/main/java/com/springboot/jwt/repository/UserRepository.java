package com.springboot.jwt.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.jwt.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{

	Optional<User> findByEmailAndPassword(String email, String password);

	Optional<User> findById(Long userId);
	
	Optional<User> findByEmail(String email);
}
