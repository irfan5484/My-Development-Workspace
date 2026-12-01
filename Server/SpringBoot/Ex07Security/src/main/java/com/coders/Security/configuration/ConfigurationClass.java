package com.coders.Security.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;



@Configuration
@EnableWebSecurity
public class ConfigurationClass {
	
	@Bean
	public SecurityFilterChain getSecurityFilterChain(HttpSecurity http) {
		
		return
		 http.csrf(t->t.disable())
//		.authorizeHttpRequests(t->t.requestMatchers("/abc","/xyz").permitAll())
//		.authorizeHttpRequests(t->t.requestMatchers("/*a*").permitAll())
		.authorizeHttpRequests(t->t.requestMatchers("/abc").permitAll())
		.authorizeHttpRequests(t->t.anyRequest().authenticated())
		.formLogin(Customizer.withDefaults())
		.httpBasic(Customizer.withDefaults())
		
		.build();  
		
	}
}
