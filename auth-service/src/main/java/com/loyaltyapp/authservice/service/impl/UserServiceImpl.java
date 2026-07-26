package com.loyaltyapp.authservice.service.impl;

import com.loyaltyapp.authservice.util.JwtUtil;

import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.loyaltyapp.authservice.dto.LoginRequest;
import com.loyaltyapp.authservice.dto.LoginResponse;
import com.loyaltyapp.authservice.dto.RegisterRequest;
import com.loyaltyapp.authservice.entity.User;
import com.loyaltyapp.authservice.exception.DuplicateEmailException;
import com.loyaltyapp.authservice.repository.UserRepository;
import com.loyaltyapp.authservice.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Map<String, Object> register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException("Email is already registered");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("STORE_ADMIN");
        user.setUsername(request.getUsername());
        user = userRepository.save(user);
        return Map.of(
                "id", user.getId(),
                "email", user.getEmail());
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Email or password is incorrect"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Email or password is incorrect");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
        return new LoginResponse(token);

    }

}
