package com.coders.jwt.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.coders.jwt.filter.JwtFilter;
import com.coders.jwt.jwt.JwtUtil;

@Configuration
@EnableWebSecurity
public class ConfigClass {
	
	@Autowired
	JwtFilter filter;
	
	
	@Bean
	public SecurityFilterChain getseSecurityFilterChain(HttpSecurity http)  {

	    return http
	            .csrf(t -> t.disable())
	            .authorizeHttpRequests(t -> t.requestMatchers("/signin").permitAll())
	            .authorizeHttpRequests(t -> t.requestMatchers("/hai").hasRole("ADMIN"))
	            .authorizeHttpRequests(t -> t.anyRequest().authenticated())
	            .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
	            .formLogin(Customizer.withDefaults())
	            .httpBasic(Customizer.withDefaults())
	            .build();
	}
	
	
}
