package com.coders.jwt.filter;

import java.io.IOException;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.coders.jwt.config.ConfigClass;
import com.coders.jwt.jwt.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@Component
public class JwtFilter extends OncePerRequestFilter{

   
	
	@Autowired
	JwtUtil util;

	
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
//		// Skip signin request
//        if (request.getServletPath().equals("/signin")) {
//            filterChain.doFilter(request, response);
//            return;
//        }

		// free endpoints
		String path = request.getRequestURI();
		
		if(path.equals("/signin")) {
			System.out.println("reached.............");
			filterChain.doFilter(request, response);
			return;
		}
		
		// checking bearer token
		String header = request.getHeader("Authorization");
		String token = header.substring(7);
		System.out.print(token);
		
		if (header == null || !header.startsWith("Bearer ")) {
			
//			response.setStatus(201);
			response.getWriter().write("header is not correct bearer token");
			return;
			
		}
		
		
		if(header!=null && header.startsWith("Bearer ")) {
	
			if(util.validToken(token)) {
				UsernamePasswordAuthenticationToken aut=new UsernamePasswordAuthenticationToken(util.extractUserName(token), null, Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN")));
				
				SecurityContextHolder.getContext().setAuthentication(aut);
				
				
				
				filterChain.doFilter(request, response);
				
			}
			
			response.setStatus(401);
			response.getWriter().write("token is not valid ");
			return;
			
			
		}
		
		
		
		
		filterChain.doFilter(request, response);
		
	}
	
	
	
}
