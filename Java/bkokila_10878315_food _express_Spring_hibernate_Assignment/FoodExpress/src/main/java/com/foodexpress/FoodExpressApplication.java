package com.foodexpress;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.*;
import org.springframework.security.crypto.bcrypt.*;

@SpringBootApplication
public class FoodExpressApplication {
	public static void main(String[] args) {
		SpringApplication.run(FoodExpressApplication.class, args);
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
