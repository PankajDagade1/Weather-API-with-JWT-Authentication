package com.example.weather.service;

import com.example.weather.entity.SignUpRequestDto;
import com.example.weather.entity.SignUpResponseDto;

public interface SignUpService {
	
	
	SignUpResponseDto signup(SignUpRequestDto signRequestDto);

}
