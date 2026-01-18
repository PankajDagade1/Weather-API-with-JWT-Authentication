package com.example.weather.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.weather.entity.LoginRequestDto;
import com.example.weather.entity.LoginResponseDto;
import com.example.weather.entity.SignUpRequestDto;
import com.example.weather.entity.SignUpResponseDto;
import com.example.weather.service.AuthService;
import com.example.weather.service.impl.SignUpServiceImpl;

@RestController
public class AuthController {
	
	@Autowired private AuthService authService;
	
	@Autowired private SignUpServiceImpl signupServiceImpl;
	
	@PostMapping("/authenticate")
	public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
		
		LoginResponseDto  logged = authService.login(loginRequestDto);
		return new ResponseEntity<LoginResponseDto>(logged, HttpStatus.OK);
	}
	
	@PostMapping("/signup")
	public ResponseEntity<SignUpResponseDto> signup(
			@RequestBody SignUpRequestDto signRequestDto
			)
	{
		SignUpResponseDto signupResponseDto = signupServiceImpl.signup(signRequestDto);
		return new ResponseEntity<SignUpResponseDto>(signupResponseDto, HttpStatus.OK);
	}

}
