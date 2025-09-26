package com.security.learn.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class WebSecurityConfig {
	
	private final PasswordEncoder passwordEncoder;
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
		return httpSecurity.
		authorizeHttpRequests(auth -> auth
	            .requestMatchers("/admin/**").hasAnyRole("ADMIN")
	            .requestMatchers("/patients/**").hasAnyRole("PATIENT")
	            .anyRequest().permitAll()
	        )
	        //.formLogin(Customizer.withDefaults())
			.httpBasic(Customizer.withDefaults())
	        .build();
		
	}
	@Bean
	UserDetailsService userDetailService() {
		UserDetails user1=User.withUsername("admin")
				.password(passwordEncoder.encode("admin123"))
				.roles("ADMIN")
				.build();
		UserDetails user2=User.withUsername("patient")
				.password(passwordEncoder.encode("patient123"))
				.roles("PATIENT")
				.build();
		return new InMemoryUserDetailsManager(user1,user2);
	}
	

}
