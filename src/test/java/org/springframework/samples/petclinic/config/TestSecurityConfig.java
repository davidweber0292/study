package org.springframework.samples.petclinic.config;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Profile("test")
public class TestSecurityConfig {

	@PostConstruct
	void init() {
		System.out.println("TestSecurityConfig loaded");
	}

	@Bean
	SecurityFilterChain testSecurityFilterChain(HttpSecurity http) throws Exception {

		System.out.println("Test SecurityFilterChain created");

		http.csrf(csrf -> csrf.disable())
			.authorizeHttpRequests(auth -> auth.requestMatchers("/oups").permitAll().anyRequest().permitAll());

		return http.build();
	}

}
