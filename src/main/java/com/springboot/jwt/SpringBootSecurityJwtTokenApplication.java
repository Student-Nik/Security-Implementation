package com.springboot.jwt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootSecurityJwtTokenApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootSecurityJwtTokenApplication.class, args);
	}

	/*
	 dependencies : jjwt-api,jjwt-impl,jjwt-jackson
	 download from internet.
	 
	 <dependency>
       <groupId>io.jsonwebtoken</groupId>
       <artifactId>jjwt-api</artifactId>
      <version>0.12.3</version> <!-- or latest -->
    </dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.12.3</version>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId> <!-- or jjwt-gson if you prefer -->
    <version>0.12.3</version>
    <scope>runtime</scope>
</dependency>

	 */
}
