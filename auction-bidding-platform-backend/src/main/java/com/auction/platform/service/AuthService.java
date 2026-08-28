package com.auction.platform.service;

import com.auction.platform.dto.AuthDTOs;

public interface AuthService {
    AuthDTOs.JwtAuthResponse register(AuthDTOs.RegisterRequest request);
    AuthDTOs.JwtAuthResponse login(AuthDTOs.LoginRequest request);
}
