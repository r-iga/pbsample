package com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.service.UserAccountService;

@Configuration
public class AuthenticationConfiguration {

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	CommandLineRunner initTestUsers(UserAccountService userAccountService) {
		return args -> {
			/** テスト用ユーザの生成 **/
			userAccountService.registerUser(1, "user", "password");
			userAccountService.registerAdmin(2, "admin", "password");
		};
	}
}
