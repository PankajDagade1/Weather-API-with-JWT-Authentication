package com.example.weather.service;



import com.example.weather.entity.LoginRequestDto;
import com.example.weather.entity.LoginResponseDto;
import com.example.weather.entity.SignUpRequestDto;
import com.example.weather.entity.SignUpResponseDto;

public interface AuthService {

	LoginResponseDto login(LoginRequestDto loginRequestDto);

	

	

}
