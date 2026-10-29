package org.springframework.samples.petclinic.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Profile("!test")
public class SecurityConfig {

	@Bean
	public InMemoryUserDetailsManager userDetailsService() {

		UserDetails admin = User.builder().username("admin").password("{noop}admin").roles("ADMIN").build();
		UserDetails vet = User.builder().username("vet").password("{noop}vet").roles("VET").build();

		return new InMemoryUserDetailsManager(admin, vet);
	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		System.out.println("PRODUCTION FILTER CHAIN");
		http.authorizeHttpRequests(auth -> auth.requestMatchers("/css/**")
			.permitAll()
			.requestMatchers("/webjars/**")
			.permitAll()
			.requestMatchers("/oups")
			.permitAll()
			.requestMatchers("/error")
			.permitAll()
			.anyRequest()
			.authenticated()).formLogin(Customizer.withDefaults());

		return http.build();
	}

}
