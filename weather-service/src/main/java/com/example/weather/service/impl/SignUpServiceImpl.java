package com.example.weather.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.weather.entity.SignUpRequestDto;
import com.example.weather.entity.SignUpResponseDto;
import com.example.weather.entity.User;
import com.example.weather.repository.UserRepository;
import com.example.weather.service.SignUpService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class SignUpServiceImpl implements SignUpService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public SignUpResponseDto signup(SignUpRequestDto signRequestDto) {

        // 1️⃣ Check if user exists
        if (userRepository.findByUsername(signRequestDto.getUsername()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        // 2️⃣ Create new User entity
        User newUser = new User();
        newUser.setUsername(signRequestDto.getUsername());
        newUser.setPassword(passwordEncoder.encode(signRequestDto.getPassword()));
      
        // 3️⃣ Save user
        User savedUser = userRepository.save(newUser);

        // 4️⃣ Return response DTO
        return new SignUpResponseDto(savedUser.getId(), savedUser.getUsername());
    }
}

