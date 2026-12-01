package com.coders.jwt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coders.jwt.dto.LoginRequest;
import com.coders.jwt.entity.User;
import com.coders.jwt.jwt.JwtUtil;
import com.coders.jwt.repository.UserRepo;

@Service
public class UserService {

	@Autowired
	UserRepo repo;
	
	@Autowired
	JwtUtil util;
	
	public String login(LoginRequest request) {
		// TODO Auto-generated method stub
		
		User user =repo.findByUsername(request.getUsername());
		
		if(user!=null && request.getPassword().equals(user.getPassword())) {
			
			return util.generateToken(user.getUsername());
			
		}
		
		return "invalid username or password";
		
	}

}
