package com.zaidan.catatankeuanganapi.service;

import com.zaidan.catatankeuanganapi.dto.AuthResponse;
import com.zaidan.catatankeuanganapi.dto.LoginRequest;
import com.zaidan.catatankeuanganapi.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}