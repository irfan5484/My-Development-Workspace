package com.coders.EX10springoauth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;





@Configuration
@EnableWebSecurity
public class ConfigClass {

	@Bean
	public SecurityFilterChain getSecurityFilterChain(HttpSecurity http) {
		return http.csrf(t->t.disable())
				.authorizeHttpRequests(t->t.requestMatchers("/hai").permitAll())
				.authorizeHttpRequests(t->t.anyRequest().authenticated())
				.oauth2Login(Customizer.withDefaults())
//				.formLogin(Customizer.withDefaults())
				.httpBasic(Customizer.withDefaults())
				.build();
		
	}
}
