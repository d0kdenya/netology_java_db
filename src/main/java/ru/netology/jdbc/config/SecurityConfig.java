package ru.netology.jdbc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true, prePostEnabled = true)
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/persons/by-city").permitAll()
						.anyRequest().authenticated()
				)
				.formLogin(Customizer.withDefaults());
		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public UserDetailsService userDetailsService(PasswordEncoder encoder) {
		UserDetails reader = User.builder()
				.username("reader")
				.password(encoder.encode("password"))
				.roles("READ")
				.build();
		UserDetails writer = User.builder()
				.username("writer")
				.password(encoder.encode("password"))
				.roles("WRITE")
				.build();
		UserDetails moderator = User.builder()
				.username("moderator")
				.password(encoder.encode("password"))
				.roles("WRITE", "DELETE")
				.build();
		UserDetails deleter = User.builder()
				.username("deleter")
				.password(encoder.encode("password"))
				.roles("DELETE")
				.build();
		return new InMemoryUserDetailsManager(reader, writer, moderator, deleter);
	}
}
