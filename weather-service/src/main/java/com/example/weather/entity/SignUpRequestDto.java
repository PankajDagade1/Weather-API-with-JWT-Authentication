package com.example.weather.entity;

import lombok.Data;

@Data
public class SignUpRequestDto {
	
	private Long id;
	private String username;
	private String password;

}
