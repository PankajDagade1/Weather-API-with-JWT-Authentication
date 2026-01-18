package com.example.weather.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.example.weather.entity.AuthUtil;
import com.example.weather.entity.LoginRequestDto;
import com.example.weather.entity.LoginResponseDto;
import com.example.weather.entity.SignUpRequestDto;
import com.example.weather.entity.SignUpResponseDto;
import com.example.weather.entity.User;
import com.example.weather.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {
	
	@Autowired private AuthenticationManager authManager;
	
	@Autowired private AuthUtil authUtil;

	@Override
	public LoginResponseDto login(LoginRequestDto loginRequestDto) {

	    Authentication authentication = authManager.authenticate(
	        new UsernamePasswordAuthenticationToken(
	            loginRequestDto.getUsername(),
	            loginRequestDto.getPassword()
	        )
	    );

	    User user = (User) authentication.getPrincipal();
	    String token = authUtil.generateAccessToken(user);

	    return new LoginResponseDto(token, user.getId());
	}


	
}
