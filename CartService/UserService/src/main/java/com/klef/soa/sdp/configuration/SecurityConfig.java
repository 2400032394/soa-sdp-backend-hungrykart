package com.klef.soa.sdp.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.klef.soa.sdp.security.JwtFilter;

@Configuration
public class SecurityConfig {

	@Autowired
	private JwtFilter jwtFilter;

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)
			throws Exception {

		http
			.csrf(csrf -> csrf.disable())

			.sessionManagement(session ->
				session.sessionCreationPolicy(
					SessionCreationPolicy.STATELESS))

			.authorizeHttpRequests(auth -> auth

				.requestMatchers(
					"/user/add",
					"/user/login",
					"/swagger-ui/**",
					"/swagger-ui.html",
					"/v3/api-docs/**"
				).permitAll()

				.requestMatchers(
					"/user/displayall",
					"/user/delete/**"
				).hasRole("ADMIN")

				.requestMatchers(
					"/user/display/**",
					"/user/update/**"
				).hasAnyRole("USER", "ADMIN")

				.anyRequest().authenticated()
			)

			.addFilterBefore(
				jwtFilter,
				UsernamePasswordAuthenticationFilter.class
			);

		return http.build();
	}
}