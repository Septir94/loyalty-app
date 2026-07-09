package com.loyaltyapp.authservice.service;


import java.util.Map;

import com.loyaltyapp.authservice.dto.LoginRequest;
import com.loyaltyapp.authservice.dto.LoginResponse;
import com.loyaltyapp.authservice.dto.RegisterRequest;


public interface UserService {
    Map<String, Object> register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}
