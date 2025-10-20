package com.springboot.jwt.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class AppSecurityConfiguration {

	@Autowired
	private JWTTokenFilter jwtTokenFilter;
	
	@Bean
	AuthenticationManager getAuthenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		System.out.println("Creating an instance of authentication manager.");
		return authenticationConfiguration.getAuthenticationManager();
	}
	
	// Pending : Encryption for password.
	@Bean
	BCryptPasswordEncoder getBCryptPasswordEncoder() {
		System.out.println("BCryptPasswordEncoder : Instance Creating!");
		return new BCryptPasswordEncoder();
	}
	
	// Security Filter Chain : (Segregating Public / Protected API)
	
	@Bean
	public SecurityFilterChain securityConfig(HttpSecurity httpSecurity) throws Exception {
		
		System.out.println("AppSecurityConfiguration : Configuring the security rules");
		
		httpSecurity.csrf(csrf -> csrf.disable()) // Not allowed from other sites
		            //.cors(cors -> cors.disable())
		            .authorizeHttpRequests(reqs -> 
		                                          reqs
		                                          .requestMatchers("/public/**")
		                                           .permitAll()
		                                           .anyRequest()
		                                           .authenticated()
		                                          ).addFilterBefore(this.jwtTokenFilter, UsernamePasswordAuthenticationFilter.class);
		return httpSecurity.build();
	}
}
// 